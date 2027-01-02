import { spawn } from 'node:child_process';
import { createServer } from 'node:net';
import { mkdir, copyFile, writeFile, rm } from 'node:fs/promises';
import { createWriteStream } from 'node:fs';
import { basename, join } from 'node:path';

const PRET = /\bDone \([\d.,]+s\)!/;

export async function portLibre() {
  const s = createServer();
  await new Promise((ok, ko) => s.once('error', ko).listen(0, '127.0.0.1', ok));
  const { port } = s.address();
  await new Promise(ok => s.close(ok));
  return port;
}

/** Prépare un dossier de serveur neuf : même point de départ à chaque test. */
export async function preparer(dossier, { plugins, tests = [], port }) {
  await rm(dossier, { recursive: true, force: true });
  await mkdir(join(dossier, 'plugins', 'WereWolfPlugin', 'addons'), { recursive: true });
  for (const p of plugins) await copyFile(p.jar, join(dossier, 'plugins', ...(p.addon ? ['WereWolfPlugin', 'addons'] : []), basename(p.jar)));
  if (tests.length) await mkdir(join(dossier, 'plugins', 'WereWolfTestKit', 'tests'), { recursive: true });
  for (const [i, t] of tests.entries()) await copyFile(t, join(dossier, 'plugins', 'WereWolfTestKit', 'tests', `${i}-${basename(t)}`));
  await writeFile(join(dossier, 'eula.txt'), 'eula=true\n');
  await writeFile(join(dossier, 'server.properties'), [
    `server-port=${port}`, 'server-ip=127.0.0.1',
    'online-mode=false',            // les bots n'ont pas de compte Mojang
    'enforce-secure-profile=false', // idem, à partir de la 1.19
    'level-seed=werewolf',          // même monde à chaque test
    'max-tick-time=-1',             // la génération de la carte peut bloquer un tick
    'allow-flight=true',            // les bots ne tombent pas
    'spawn-protection=0', 'view-distance=4', 'max-players=60', 'allow-nether=false', ''
  ].join('\n'));
  // Une partie de test ne doit jamais être publiée ; en debug, aucune victoire n'est détectée.
  await writeFile(join(dossier, 'plugins', 'WereWolfPlugin', 'config.yml'),
    'lang: fr_FR\ndefault_lobby: true\nserver_uuid:\ndebug: false\npublication:\n  enabled: false\n');
}

export class Serveur {
  lignes = [];
  #processus; #fin; #attentes = new Set();

  constructor(dossier, commande) { this.dossier = dossier; this.commande = commande; }

  async demarrer(delai) {
    const [exe, ...args] = this.commande;
    this.#processus = spawn(exe, args, { cwd: this.dossier });
    const journal = createWriteStream(join(this.dossier, 'console.log'));
    for (const flux of [this.#processus.stdout, this.#processus.stderr]) {
      let reste = '';
      flux.setEncoding('utf8').on('data', bout => {
        journal.write(bout);
        const morceaux = (reste + bout).split('\n');
        reste = morceaux.pop();
        for (const l of morceaux) { this.lignes.push(l); for (const a of this.#attentes) a.ligne(l); }
      });
    }
    this.#processus.stdin.on('error', () => {});
    this.#fin = new Promise(ok => {
      const finir = raison => { this.arret = raison; for (const a of this.#attentes) a.fin(raison); ok(); };
      this.#processus.once('error', e => finir(e.message)).once('exit', (c, s) => finir(`code ${c ?? s}`));
    });
    await this.attendre(PRET, delai, 'le démarrage du serveur');
  }

  attendre(motif, delai, quoi) {
    if (this.lignes.some(l => motif.test(l))) return Promise.resolve();
    if (this.arret) return Promise.reject(new Error(`Serveur arrêté (${this.arret}) en attendant ${quoi}`));
    return new Promise((ok, ko) => {
      const finir = (f, v) => { clearTimeout(minuteur); this.#attentes.delete(a); f(v); };
      const a = {
        ligne: l => motif.test(l) && finir(ok),
        fin: r => finir(ko, new Error(`Serveur arrêté (${r}) en attendant ${quoi}`))
      };
      const minuteur = setTimeout(() => finir(ko, new Error(`Délai dépassé (${delai / 1000} s) en attendant ${quoi}`)), delai);
      this.#attentes.add(a);
    });
  }

  /** Appelle action pour chaque nouvelle ligne de la console, jusqu'à l'arrêt du serveur. */
  suivre(action, fin) { this.#attentes.add({ ligne: action, fin }); }

  console(commande) { this.#processus.stdin.write(`${commande}\n`); }

  /** Arrêt propre, pour que les erreurs de onDisable soient vues aussi. */
  async arreter(delai = 60_000) {
    if (!this.#processus || this.arret) return;
    this.console('stop');
    const minuteur = setTimeout(() => { this.force = true; this.#processus.kill('SIGKILL'); }, delai);
    await this.#fin;
    clearTimeout(minuteur);
  }
}
