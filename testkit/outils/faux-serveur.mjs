// Imite la console de Spigot et parle le vrai protocole Minecraft. Usage : faux-serveur.mjs <port> <version> <mode>
import { createRequire } from 'node:module';
import readline from 'node:readline';
const require = createRequire(createRequire(import.meta.url).resolve('mineflayer'));
const mc = require('minecraft-protocol');
const nbt = require('prismarine-nbt');
const [port, version, mode] = [Number(process.argv[2]), process.argv[3], process.argv[4]];
const mcData = require('minecraft-data')(version);
const log = (niveau, m) => console.log(`[12:00:00] [Server thread/${niveau}]: ${m}`);

if (mode !== 'inactif') log('INFO', '[WereWolfPlugin] Enabling WereWolfPlugin v1.14');
if (mode.startsWith('roles')) log('INFO', '[WereWolfTestKit] Enabling WereWolfTestKit v1.0');
if (mode === 'crash') { console.log('boum'); process.exit(1); }
const s = mc.createServer({ 'online-mode': false, host: '127.0.0.1', port, version, enforceSecureProfile: false });
s.on('listening', () => {
  log('INFO', 'Done (1.234s)! For help, type "help" or "?"');
  if (mode === 'addon') setTimeout(() => log('INFO', '[WereWolfPlugin] Addon mon_addon loaded from mon-addon.jar'), 300);
});
s.on('playerJoin', client => {
  const p = mcData.loginPacket ?? { dimension: 0, difficulty: 2, maxPlayers: 20, levelType: 'default', reducedDebugInfo: false };
  client.write('login', { ...p, entityId: client.id, isHardcore: false, gameMode: 0, enforceSecureProfile: false });
  client.write('position', { teleportId: 1, x: 0, y: 80, z: 0, dx: 0, dy: 0, dz: 0, yaw: 0, pitch: 0, flags: mcData.version['>=']('1.21.3') ? {} : 0 });
  client.write('update_health', { health: 20, food: 20, foodSaturation: 5 });
  if (mode === 'exclusion') setTimeout(() => client.end('dehors'), 500);
  const repondre = commande => {
    if (!/^\/?ww$/.test(commande) || mode === 'muet') return;
    if (mode === 'exception') {
      log('WARN', 'java.lang.NoSuchMethodError: org.bukkit.Truc.machin()V');
      log('WARN', '\tat fr.ph1lou.werewolfplugin.Main.onEnable(Main.java:64)');
    }
    const texte = '[LG] /ww role /ww compo';
    if (mcData.supportFeature('signedChat')) {
      client.write('system_chat', { isActionBar: false, content: mcData.supportFeature('chatPacketsUseNbtComponents')
        ? nbt.comp({ text: nbt.string(texte) }) : JSON.stringify({ text: texte }) });
    } else client.write('chat', { message: JSON.stringify({ text: texte }), position: 0, sender: '0' });
  };
  client.on('chat', d => repondre(d.message));
  client.on('chat_command', d => repondre(d.command));
  client.on('chat_command_signed', d => repondre(d.command));
});
const kit = m => log('INFO', `[WereWolfTestKit] @@${m}`);
const connectes = () => Object.values(s.clients).filter(c => c.state === 'play').length;
const attendreJoueurs = async n => { while (connectes() !== n) await new Promise(ok => setTimeout(ok, 50)); };
async function jouerRoles() {
  kit('TOTAL 2');
  kit('DEBUT A.a'); kit('JOUEURS 4'); await attendreJoueurs(4); kit('OK A.a|3|');
  kit('DEBUT A.b'); kit('JOUEURS 1'); await attendreJoueurs(1);
  kit(mode === 'roles-echec' ? 'ECHEC A.b|2|Le loup a survécu (A.java:12)' : 'OK A.b|2|');
  kit('FIN ');
}
readline.createInterface({ input: process.stdin }).on('line', l => { if (l === 'testkit 1 1') jouerRoles(); if (l === 'stop') { log('INFO', 'Stopping server'); process.exit(0); } });
