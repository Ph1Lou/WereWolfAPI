import { join } from 'node:path';
import { lireAddon, lirePlugin } from './jar.js';
import { annonceAddon, analyser, estActive, resumer } from './journal.js';
import { Bot } from './bots.js';
import { executerTests } from './roles.js';
import { Serveur, portLibre, preparer } from './serveur.js';

const pause = ms => new Promise(ok => setTimeout(ok, ms));

/**
 * Le serveur démarre, les plugins s'activent, des joueurs rejoignent la partie, le plugin
 * leur répond, les tests de rôles passent et rien ne casse jusqu'à l'arrêt.
 */
export async function tester({
  version, plugin, addons = [], kit, tests = [], part, commande, dossier, joueurs = 3,
  delaiDemarrage = 300_000, observation = 10_000, ignorer = [], dire = () => {}
}) {
  const plugins = [lirePlugin(plugin), ...addons.map(lireAddon), ...(tests.length ? [lirePlugin(kit)] : [])];
  const port = await portLibre();
  await preparer(dossier, { plugins, tests, port });
  const serveur = new Serveur(dossier, commande({ port }));
  const bots = [];
  const echecs = [];

  const etape = async (nom, action) => {
    if (echecs.length) return;
    try { await action(); dire(`✔ ${nom}`); } catch (e) { echecs.push(`${nom} : ${e.message}`); dire(`✘ ${nom} : ${e.message}`); }
  };

  try {
    await etape('Le serveur démarre', () => serveur.demarrer(delaiDemarrage));
    for (const p of plugins) {
      await etape(`${p.nom} s'active`, () => {
        // Les addons se chargent au premier tick, juste après le démarrage.
        if (p.addon) return serveur.attendre(annonceAddon(p.nom), 30_000, `le chargement de ${p.nom}`);
        if (!estActive(serveur.lignes, p.nom)) throw new Error('absent des plugins activés');
      });
    }
    await etape(`${joueurs} joueurs rejoignent`, async () => {
      for (let i = 1; i <= joueurs; i++) bots.push(await Bot.connecter({ nom: `Testeur${i}`, port, version }));
    });
    // L'aide est construite à partir du registre : elle ne répond que si le scan a abouti.
    await etape('Le plugin répond à /ww', () => bots[0].commander('/ww', /\/ww \S+/));
    await etape('Les joueurs restent connectés', async () => {
      await pause(observation);
      const partis = bots.filter(b => b.fin);
      if (partis.length) throw new Error(partis.map(b => `${b.nom} (${b.fin})`).join(', '));
      if (serveur.arret) throw new Error(`le serveur s'est arrêté (${serveur.arret})`);
    });
    if (tests.length && !echecs.length) echecs.push(...await executerTests({ serveur, bots, version, port, part, dire }));
  } finally {
    const arret = serveur.lignes.findIndex(l => /Stopping (the )?server/.test(l));
    if (arret >= 0) dire(['  Le serveur s\'est arrêté tout seul :', ...serveur.lignes.slice(Math.max(0, arret - 15), arret + 1).map(l => `    ${l}`)].join('\n'));
    for (const b of bots) b.quitter();
    await serveur.arreter();
  }
  await etape('Le serveur s\'arrête proprement', () => { if (serveur.force) throw new Error('arrêt forcé après 60 s'); });

  const { erreurs, autres, tests: pendant } = analyser(serveur.lignes, plugins, ignorer);
  // Une erreur dans second() revient chaque seconde : on ne la montre qu'une fois.
  const uniques = new Map();
  for (const [i, e] of erreurs.entries()) {
    const cle = resumer(e, plugins).slice(0, 8).join('\n');
    const vu = uniques.get(cle) ?? { texte: e, fois: 0, tests: new Set() };
    vu.fois++;
    if (pendant[i]) vu.tests.add(pendant[i]);
    uniques.set(cle, vu);
  }
  for (const { texte } of uniques.values()) echecs.push(`Erreur dans les logs :\n${texte}`);
  dire(erreurs.length ? `✘ ${uniques.size} erreur(s) différente(s) des plugins dans les logs` : '✔ Aucune erreur des plugins dans les logs');
  for (const { texte, fois, tests: t } of uniques.values()) dire([`  ${fois} fois${t.size ? ` pendant ${[...t].join(', ')}` : ''} :`, ...resumer(texte, plugins).map(l => `    ${l}`)].join('\n'));
  if (autres.length) {
    dire(`ℹ ${autres.length} erreur(s) du serveur, sans lien avec les plugins : voir ${join(dossier, 'console.log')}`);
    // Quand le serveur s'arrête en plein test, l'explication est ici.
    if (echecs.length) for (const texte of autres.slice(-3)) dire(resumer(texte, plugins).map(l => `    ${l}`).join('\n'));
  }
  return { reussi: echecs.length === 0, echecs, autres };
}
