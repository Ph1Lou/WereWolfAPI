import test from 'node:test';
import assert from 'node:assert/strict';
import { analyser, blocs, estActive, resumer } from '../src/journal.js';
import { javaPour } from '../src/versions.js';

const plugins = [{ jar: '/x/werewolfplugin-1.14.jar', nom: 'WereWolfPlugin', paquet: 'fr.ph1lou.werewolfplugin' }];
const w = m => `[12:00:00] [Server thread/WARN]: ${m}`;

test('printStackTrace du plugin : une seule erreur', () => {
  const { erreurs } = analyser([w('java.lang.NullPointerException'), w('\tat org.bukkit.X.y(X.java:1)'), w('\tat fr.ph1lou.werewolfplugin.Main.a(Main.java:2)')], plugins);
  assert.equal(erreurs.length, 1);
});
test('exception journalisée dans un événement', () => {
  const { erreurs } = analyser(['[12:00:00 ERROR]: Could not pass event PlayerJoinEvent to WereWolfPlugin v1.14', 'org.bukkit.event.EventException', '\tat fr.ph1lou.werewolfplugin.A.b(A.java:1)', 'Caused by: java.lang.Error: x'], plugins);
  assert.equal(erreurs.length, 1);
});
test('rôle ignoré au chargement', () => {
  assert.equal(analyser([w('[WereWolfPlugin] Skipping class fr.x.Role of werewolf')], plugins).erreurs.length, 1);
});
test('erreur du serveur seul : signalée à part', () => {
  const r = analyser(['[12:00:00] [Server thread/ERROR]: No key layers in MapLike[{}]'], plugins);
  assert.deepEqual([r.erreurs.length, r.autres.length], [0, 1]);
});
test('site des contributeurs injoignable : pas une erreur', () => {
  assert.equal(analyser([w('[WereWolfPlugin] Unable to read contributeurs.json online: java.io.IOException: 503')], plugins).erreurs.length, 0);
});
test('erreur connue ignorée', () => {
  assert.equal(analyser([w('[WereWolfPlugin] Skipping class A')], plugins, [/Skipping class A/]).erreurs.length, 0);
});
test('activation', () => {
  assert.ok(estActive(['[12:00:00] [Server thread/INFO]: [WereWolfPlugin] Enabling WereWolfPlugin v1.14'], 'WereWolfPlugin'));
  assert.ok(!estActive(['[WereWolfPlugin] Loading WereWolfPlugin v1.14'], 'WereWolfPlugin'));
});
test('version de Java', () => {
  assert.deepEqual(['1.8.8', '1.16.5', '1.17.1', '1.20.4', '1.20.6', '1.21.4', '26.1'].map(javaPour), [8, 8, 17, 17, 21, 21, 25]);
  assert.throws(() => javaPour('latest'));
});
test('résumé : garde la cause et les appels du plugin', () => {
  const pile = ['Boum', ...Array(20).fill('\tat net.minecraft.A.b(A.java:1) ~[spigot.jar:1]'), '\tat fr.ph1lou.werewolfplugin.X.y(X.java:3) ~[?:?]', 'Caused by: java.lang.Error: x', '\tat a.B.c(B.java:1)'];
  const r = resumer(pile.join('\n'), plugins, 2);
  assert.deepEqual(r, ['Boum', '\tat net.minecraft.A.b(A.java:1)', '\tat net.minecraft.A.b(A.java:1)', '\t...', '\tat fr.ph1lou.werewolfplugin.X.y(X.java:3)', 'Caused by: java.lang.Error: x', '\tat a.B.c(B.java:1)']);
});
test('bruit de Spigot : ignoré pendant l\'arrêt seulement', () => {
  const bruit = ['[12:00:00] [Server thread/ERROR]: Exception generating new chunk', 'java.lang.IllegalStateException: AsyncStructureSpawnEvent cannot be triggered asynchronously from primary server thread.', 'WereWolfPlugin'];
  const arret = '[12:00:00] [Server thread/INFO]: Stopping the server';
  assert.equal(analyser([arret, ...bruit], plugins).erreurs.length, 0);
  assert.equal(analyser([...bruit, arret], plugins).erreurs.length, 1);
  assert.equal(analyser([arret, w('java.lang.Error: x'), w('\tat fr.ph1lou.werewolfplugin.Main.onDisable(Main.java:1)')], plugins).erreurs.length, 1);
});
test('ancien format de console : un bloc par message', () => {
  const lignes = ['[21:52:15 INFO]: Loading properties', '[21:52:16 INFO]: [WereWolfTestKit] @@DEBUT A.a', '[21:52:17 WARN]: java.lang.Error: x', '[21:52:17 WARN]: \tat fr.ph1lou.werewolfplugin.Main.a(Main.java:2)', '[21:52:18 INFO]: suite'];
  assert.equal(blocs(lignes).length, 4);
  const r = analyser(lignes, plugins);
  assert.deepEqual([r.erreurs.length, r.tests], [1, ['A.a']]);
});
