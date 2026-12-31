import { join } from 'node:path';
import { lirePlugin } from './jar.js';
import { analyser, estActive, resumer } from './journal.js';
import { Bot } from './bots.js';
import { Serveur, portLibre, preparer } from './serveur.js';

const pause = ms => new Promise(ok => setTimeout(ok, ms));

/**
 * Test de démarrage : le serveur démarre, les plugins s'activent, des joueurs
 * rejoignent la partie, le plugin leur répond et rien ne casse jusqu'à l'arrêt.
 */
export async function testerDemarrage({
  version, plugin, addons = [], commande, dossier, joueurs = 3,
  delaiDemarrage = 300_000, observation = 10_000, ignorer = [], dire = () => {}
}) {
  const plugins = [plugin, ...addons].map(lirePlugin);
  const port = await portLibre();
  await preparer(dossier, { plugins, port });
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
  } finally {
    for (const b of bots) b.quitter();
    await serveur.arreter();
  }
  await etape('Le serveur s\'arrête proprement', () => { if (serveur.force) throw new Error('arrêt forcé après 60 s'); });

  const { erreurs, autres } = analyser(serveur.lignes, plugins, ignorer);
  for (const e of erreurs) echecs.push(`Erreur dans les logs :\n${e}`);
  dire(erreurs.length ? `✘ ${erreurs.length} erreur(s) des plugins dans les logs` : '✔ Aucune erreur des plugins dans les logs');
  for (const e of erreurs) dire(resumer(e, plugins).map(l => `    ${l}`).join('\n'));
  if (autres.length) dire(`ℹ ${autres.length} erreur(s) du serveur, sans lien avec les plugins : voir ${join(dossier, 'console.log')}`);
  return { reussi: echecs.length === 0, echecs, autres };
}
