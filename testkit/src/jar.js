import AdmZip from 'adm-zip';

/** Lit le nom et la classe principale d'un plugin dans son plugin.yml. */
export function lirePlugin(jar) {
  const entree = new AdmZip(jar).getEntry('plugin.yml');
  if (!entree) throw new Error(`${jar} n'est pas un plugin : plugin.yml introuvable`);
  const texte = entree.getData().toString('utf8');
  const champ = cle => texte.match(new RegExp(`^${cle}:\\s*["']?([^"'#\\r\\n]+?)["']?\\s*(?:#.*)?$`, 'm'))?.[1];
  const nom = champ('name');
  const main = champ('main');
  if (!nom || !main) throw new Error(`${jar} : name ou main absent du plugin.yml`);
  return { jar, nom, paquet: main.split('.').slice(0, -1).join('.') };
}
