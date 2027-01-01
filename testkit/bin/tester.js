#!/usr/bin/env node
import { parseArgs } from 'node:util';
import { resolve } from 'node:path';
import { existsSync } from 'node:fs';
import { tester } from '../src/tester.js';

const AIDE = `Usage : EULA=true node bin/tester.js --version 1.8.8 --serveur spigot.jar --plugin werewolfplugin.jar

  --version   version de Minecraft du serveur
  --serveur   jar Spigot de cette version (voir scripts/construire-spigot.sh)
  --plugin    jar de WereWolfPlugin
  --addon     jar d'un addon à tester (répétable)
  --tests     jar de tests de rôles (répétable), avec --kit
  --kit       jar du kit, construit dans java/target
  --part      part des tests de rôles à faire, ex. 2/3 pour répartir sur 3 serveurs
  --java      java à utiliser (par défaut : java)
  --joueurs   nombre de bots (par défaut : 3)
  --ignorer   expression régulière d'une erreur connue à ignorer (répétable)
  --dossier   dossier de travail, effacé à chaque test (par défaut : travail/<version>)

EULA=true signifie que vous acceptez https://aka.ms/MinecraftEULA`;

const echouer = message => { console.error(`${message}\n\n${AIDE}`); process.exit(2); };

let o;
try {
  o = parseArgs({ options: {
    version: { type: 'string' }, serveur: { type: 'string' }, plugin: { type: 'string' },
    addon: { type: 'string', multiple: true, default: [] }, tests: { type: 'string', multiple: true, default: [] }, kit: { type: 'string' }, part: { type: 'string', default: '1/1' }, java: { type: 'string', default: 'java' },
    joueurs: { type: 'string', default: '3' }, ignorer: { type: 'string', multiple: true, default: [] },
    dossier: { type: 'string' }
  } }).values;
} catch (e) { echouer(e.message); }

for (const cle of ['version', 'serveur', 'plugin']) if (!o[cle]) echouer(`--${cle} est obligatoire`);
for (const jar of [o.serveur, o.plugin, ...o.addon, ...o.tests, ...(o.kit ? [o.kit] : [])]) if (!existsSync(jar)) echouer(`Fichier introuvable : ${jar}`);
if (o.tests.length && !o.kit) echouer('--kit est obligatoire avec --tests');
if (!/^[1-9]\d*\/[1-9]\d*$/.test(o.part)) echouer('--part doit être de la forme 1/3');
if (!/^[1-9]\d*$/.test(o.joueurs)) echouer('--joueurs doit être un entier positif');
if (process.env.EULA?.toLowerCase() !== 'true') echouer("L'EULA de Minecraft n'est pas acceptée");

const serveur = resolve(o.serveur);
console.log(`Kit de test WereWolf, Spigot ${o.version}`);
const { reussi } = await tester({
  version: o.version, plugin: resolve(o.plugin), addons: o.addon.map(a => resolve(a)),
  part: o.part, kit: o.kit && resolve(o.kit), tests: o.tests.map(t => resolve(t)),
  commande: () => [o.java, '-Xmx2G', '-Dfile.encoding=UTF-8', '-Dstdout.encoding=UTF-8', '-DIReallyKnowWhatIAmDoingISwear=true', '-jar', serveur, 'nogui'],
  dossier: resolve(o.dossier ?? `travail/${o.version}`), joueurs: Number(o.joueurs),
  ignorer: o.ignorer.map(r => new RegExp(r)), dire: console.log
});
console.log(reussi ? '\nRéussi' : '\nÉchec');
process.exit(reussi ? 0 : 1);
