import mineflayer from 'mineflayer';

const pause = ms => new Promise(ok => setTimeout(ok, ms));

export class Bot {
  messages = [];

  static async connecter({ nom, port, version, delai = 60_000 }) {
    const bot = new Bot();
    bot.nom = nom;
    bot.client = mineflayer.createBot({
      host: '127.0.0.1', port, username: nom, version, auth: 'offline',
      checkTimeoutInterval: 120_000, // le serveur peut se figer pendant qu'il génère la carte
      physicsEnabled: false, logErrors: false, hideErrors: true
    });
    bot.client.on('message', m => bot.messages.push(m.toString()));
    await new Promise((ok, ko) => {
      const minuteur = setTimeout(() => echec('délai dépassé'), delai);
      const echec = raison => { clearTimeout(minuteur); bot.client.end(); ko(new Error(`${nom} n'a pas pu rejoindre : ${raison}`)); };
      bot.client.once('spawn', () => { clearTimeout(minuteur); ok(); });
      bot.client.once('kicked', r => echec(`exclu, ${typeof r === 'string' ? r : JSON.stringify(r)}`));
      bot.client.once('error', e => echec(e.message));
      bot.client.once('end', r => echec(`déconnecté, ${r}`));
    });
    bot.client.removeAllListeners('kicked');
    bot.client.on('error', () => {});
    bot.client.on('kicked', r => { bot.fin ??= `exclu, ${typeof r === 'string' ? r : JSON.stringify(r)}`; });
    bot.client.on('end', r => {
      const prevu = bot.fin === 'fin du test';
      bot.fin ??= r ?? 'déconnecté';
      if (!prevu) bot.surPerte?.(bot);
    });
    return bot;
  }

  /** Envoie une commande et attend une réponse, en réessayant : le plugin finit de se charger après le serveur. */
  async commander(commande, motif, { essais = 6, delai = 5_000 } = {}) {
    for (let i = 0; i < essais; i++) {
      if (this.fin) throw new Error(`${this.nom} a été déconnecté : ${this.fin}`);
      const debut = this.messages.length;
      this.client.chat(commande);
      for (const limite = Date.now() + delai; Date.now() < limite; await pause(100)) {
        const reponse = this.messages.slice(debut).find(m => motif.test(m));
        if (reponse) return reponse;
      }
    }
    throw new Error(`${this.nom} : pas de réponse attendue à ${commande}. Derniers messages : ${JSON.stringify(this.messages.slice(-5))}`);
  }

  quitter() { this.fin ??= 'fin du test'; this.client.end(); }
}
