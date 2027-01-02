// « [12:00:00] [Server thread/INFO]: message », ou « [12:00:00 INFO]: message » sur les anciennes versions.
const ENTETE = /^(?:>\s*)?\[\d\d:\d\d:\d\d(?:\.\d+)?(?:\] ?\[(?:[^\]]*\/)?| )(INFO|WARN|ERROR|FATAL|SEVERE|DEBUG)\]:? ?(.*)$/;
const SUITE = /^\s*(?:at [\w.$/<>@-]+\(|Caused by: |\.\.\. \d+ (?:more|common))/;
const CADRE = /^\s*at [\w.$/<>@-]+\(/;
const EXCEPTION = /^(?:Caused by: )?(?:[\w$]+\.)+[\w$]*(?:Exception|Error)\b/;
const GRAVES = /Skipping class|Failed to scan module|Could not load '|Can't load the addon|Error occurred while (?:enabling|disabling)|generated an exception|Could not pass event/;

const ARRET = /^Stopping (?:the )?server/;
/**
 * Pendant l'arrêt, Spigot prend tous ses fils d'exécution pour le fil principal et refuse
 * cet événement si un chunk est encore en génération. Les plugins n'y sont pour rien.
 * De même, une tâche asynchrone peut finir juste après la désactivation de son plugin.
 */
const BRUIT_ARRET = /AsyncStructureSpawnEvent cannot be triggered asynchronously from primary server thread|Plugin attempted to register task while disabled/;

/**
 * Regroupe les lignes en blocs : un message et sa pile d'appels.
 * printStackTrace() donne un en-tête à chaque ligne de la pile, d'où SUITE.
 */
export function blocs(lignes) {
  const resultat = [];
  for (const brute of lignes) {
    const ligne = brute.replace(/\u001b\[[0-9;]*[A-Za-z]/g, '').replace(/§./g, '').replace(/\r$/, '');
    const entete = ligne.match(ENTETE);
    const texte = entete ? entete[2] : ligne;
    const dernier = resultat.at(-1);
    if (dernier && (!entete || SUITE.test(texte))) dernier.lignes.push(texte);
    else resultat.push({ niveau: entete?.[1] ?? 'INFO', lignes: [texte] });
  }
  return resultat;
}

/**
 * Erreurs qui concernent les plugins testés. Celles du serveur seul sont rendues
 * à part : elles sont affichées, mais ne font pas échouer le test.
 */
export function analyser(lignes, plugins, ignorer = []) {
  const erreurs = [];
  const tests = []; // le test en cours au moment de chaque erreur
  const autres = [];
  let arret = false;
  let test = null;
  for (const bloc of blocs(lignes)) {
    const texte = bloc.lignes.join('\n');
    test = texte.match(/@@DEBUT (\S+)/)?.[1] ?? test;
    if (/@@FIN/.test(texte)) test = null;
    arret ||= ARRET.test(texte);
    if (arret && BRUIT_ARRET.test(texte)) continue;
    const pile = bloc.lignes.some(l => CADRE.test(l));
    const grave = ['ERROR', 'FATAL', 'SEVERE'].includes(bloc.niveau) || pile
      || EXCEPTION.test(bloc.lignes[0]) || GRAVES.test(texte);
    if (!grave || ignorer.some(r => r.test(texte))) continue;
    const concerne = plugins.some(p => texte.includes(`${p.paquet}.`) || texte.includes(p.nom)
      || texte.includes(p.jar.split(/[\\/]/).at(-1)));
    (concerne ? erreurs : autres).push(texte);
    if (concerne) tests.push(test);
  }
  return { erreurs, autres, tests };
}

export function estActive(lignes, nom) {
  const n = echapper(nom);
  return lignes.some(l => new RegExp(`\\[${n}\\] Enabling ${n} v`).test(l));
}

const echapper = texte => texte.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');

/** WereWolfPlugin annonce chaque addon qu'il charge. */
export const annonceAddon = jar => new RegExp(`\\[WereWolfPlugin\\] Addon \\S+ loaded from ${echapper(jar)}`);

/** Garde l'utile d'une pile d'appels : les causes, leurs premiers appels et ceux des plugins testés. */
export function resumer(erreur, plugins, parCause = 6) {
  const resultat = [];
  let depuisCause = 0;
  let saut = false;
  for (const brute of erreur.split('\n')) {
    const ligne = brute.replace(/ ~?\[[^\]]*\]$/, '');
    if (!CADRE.test(ligne)) depuisCause = 0;
    else if (++depuisCause > parCause && !plugins.some(p => ligne.includes(`${p.paquet}.`))) {
      if (!saut) resultat.push('\t...');
      saut = true;
      continue;
    }
    saut = false;
    resultat.push(ligne);
  }
  return resultat;
}
