import { Bot } from './bots.js';

const LIGNE = /\[WereWolfTestKit\] @@([A-Z]+) ?(.*)$/;
const DELAI_SANS_NOUVELLES = 15 * 60_000;

/**
 * Lance les tests du plugin WereWolfTestKit et suit leur déroulement dans la console.
 * Chaque test demande son nombre de joueurs : on connecte ou déconnecte des bots.
 */
export async function executerTests({ serveur, bots, version, port, part = '1/1', dire }) {
  const echecs = [];
  let total = 0;
  let faits = 0;
  let ajustement = Promise.resolve();
  let voulu = bots.length;

  // Un bot perdu en route n'est pas un échec en soi, mais il explique souvent celui du test.
  const suivrePertes = bot => {
    bot.surPerte = () => {
      dire(`  ${bot.nom} a perdu la connexion pendant ${enCours} : ${bot.fin}`);
      const i = bots.indexOf(bot);
      if (i >= 0) bots.splice(i, 1);
    };
  };
  let enCours = 'la préparation';
  bots.forEach(suivrePertes);

  const ajuster = async () => {
    while (bots.length > voulu) bots.pop().quitter();
    while (bots.length < voulu) {
      const pris = new Set(bots.map(b => b.nom));
      let i = 1;
      while (pris.has(`Testeur${i}`)) i++;
      const bot = await Bot.connecter({ nom: `Testeur${i}`, port, version });
      suivrePertes(bot);
      bots.push(bot);
    }
  };

  await new Promise((ok, ko) => {
    let minuteur;
    const nouvelles = () => {
      clearTimeout(minuteur);
      minuteur = setTimeout(() => ko(new Error(`aucune nouvelle des tests depuis ${DELAI_SANS_NOUVELLES / 60_000} min`)), DELAI_SANS_NOUVELLES);
    };
    nouvelles();
    serveur.suivre(ligne => {
      const [, type, contenu] = ligne.replace(/\u001b\[[0-9;]*[A-Za-z]/g, '').trimEnd().match(LIGNE) ?? [];
      if (!type) return;
      nouvelles();
      const [nom, secondes, ...message] = contenu.split('|');
      switch (type) {
        case 'TOTAL': total = Number(contenu); break;
        case 'DEBUT':
          enCours = contenu;
          for (const b of bots) b.messages.length = 0;
          break;
        case 'LIRE': {
          const [id, joueur, motif] = contenu.split('|');
          const recherche = new RegExp(Buffer.from(motif, 'base64').toString('utf8'));
          const trouve = bots.find(b => b.nom === joueur)?.messages.map(m => m.replace(/§./g, '')).findLast(m => recherche.test(m));
          serveur.console(`testkit lu ${id} ${trouve === undefined ? '-' : Buffer.from(trouve).toString('base64')}`);
          break;
        }
        case 'JOUEURS':
          voulu = Number(contenu);
          ajustement = ajustement.then(ajuster).catch(e => dire(`  ${e.message}`));
          break;
        case 'OK': faits++; dire(`✔ ${nom} (${secondes} s)`); break;
        case 'ECHEC':
          faits++;
          dire(`✘ ${nom} (${secondes} s)\n    ${message.join('|')}`);
          echecs.push(`${nom} : ${message.join('|')}`);
          break;
        case 'FIN': clearTimeout(minuteur); ok(); break;
      }
    }, raison => { clearTimeout(minuteur); ko(new Error(`le serveur s'est arrêté (${raison})`)); });
    serveur.console(`testkit ${part.replace('/', ' ')}`);
  }).catch(e => { echecs.push(`Tests interrompus : ${e.message}`); dire(`✘ Tests interrompus : ${e.message}`); });

  await ajustement;
  if (!echecs.length && faits !== total) echecs.push(`${faits} test(s) exécuté(s) sur ${total}`);
  return echecs;
}
