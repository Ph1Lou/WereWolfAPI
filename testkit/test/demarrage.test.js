import test from 'node:test';
import assert from 'node:assert/strict';
import { mkdtemp, readFile } from 'node:fs/promises';
import { tmpdir } from 'node:os';
import { join } from 'node:path';
import { fileURLToPath } from 'node:url';
import AdmZip from 'adm-zip';
import { tester } from '../src/tester.js';

const faux = fileURLToPath(new URL('../outils/faux-serveur.mjs', import.meta.url));

async function lancer(version, mode) {
  const dossier = await mkdtemp(join(tmpdir(), 'kit-'));
  const plugin = join(dossier, 'werewolfplugin.jar');
  const zip = new AdmZip();
  zip.addFile('plugin.yml', Buffer.from('name: WereWolfPlugin\nversion: "1.14"\nmain: fr.ph1lou.werewolfplugin.Main\n'));
  zip.writeZip(plugin);
  const kit = join(dossier, 'kit.jar');
  const zipKit = new AdmZip();
  zipKit.addFile('plugin.yml', Buffer.from('name: WereWolfTestKit\nversion: "1.0"\nmain: fr.ph1lou.werewolftestkit.WereWolfTestKit\n'));
  zipKit.writeZip(kit);
  const addon = join(dossier, 'mon-addon.jar');
  const zipAddon = new AdmZip();
  zipAddon.addFile('fr/test/MonAddon.class', Buffer.from('Lfr/ph1lou/werewolfapi/annotations/ModuleWerewolf; fr/ph1lou/werewolfapi/addons/WereWolfAddon'));
  zipAddon.writeZip(addon);
  const serveur = join(dossier, 'serveur');
  const r = await tester({
    version, plugin, addons: mode.startsWith('addon') ? [addon] : [], kit, tests: mode.startsWith('roles') ? [kit] : [], dossier: serveur, observation: 1500, delaiDemarrage: 30_000, joueurs: 2,
    commande: ({ port }) => [process.execPath, faux, String(port), version, mode]
  });
  return { ...r, serveur };
}

for (const version of ['1.8.8', '1.12.2', '1.16.5', '1.19.4', '1.20.4', '1.21.4', '26.1']) {
  test(`tout va bien en ${version}`, async () => {
    const r = await lancer(version, 'ok');
    assert.deepEqual(r.echecs, []);
    assert.match(await readFile(join(r.serveur, 'plugins/WereWolfPlugin/config.yml'), 'utf8'), /enabled: false/);
  });
}
for (const [mode, attendu] of [
  ['inactif', /s'active/], ['crash', /Serveur arrêté/], ['exception', /NoSuchMethodError/],
  ['exclusion', /connecté/], ['muet', /pas de réponse/]
]) {
  test(`échec détecté : ${mode}`, async () => {
    const r = await lancer('1.21.4', mode);
    assert.equal(r.reussi, false);
    assert.match(r.echecs.join('\n'), attendu);
  });
}

test('un addon va dans le dossier de WereWolfPlugin', async () => {
  const r = await lancer('1.21.4', 'addon');
  assert.deepEqual(r.echecs, []);
  await readFile(join(r.serveur, 'plugins/WereWolfPlugin/addons/mon-addon.jar'));
});
test('échec détecté : addon ignoré', async () => {
  const r = await lancer('1.21.4', 'addon-ignore');
  assert.match(r.echecs.join('\n'), /mon-addon\.jar s'active/);
});
test('tests de rôles : le nombre de bots suit chaque test', async () => {
  const r = await lancer('1.21.4', 'roles');
  assert.deepEqual(r.echecs, []);
});
test('tests de rôles : un échec est rapporté', async () => {
  const r = await lancer('1.21.4', 'roles-echec');
  assert.match(r.echecs.join('\n'), /A\.b : Le loup a survécu/);
});
