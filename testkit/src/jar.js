import { basename } from 'node:path';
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

/** Un addon n'a pas de plugin.yml : sa classe principale étend WereWolfAddon et porte @ModuleWerewolf. */
export function lireAddon(jar) {
  const principale = new AdmZip(jar).getEntries().find(e => {
    if (!e.entryName.endsWith('.class')) return false;
    const code = e.getData();
    return code.includes('Lfr/ph1lou/werewolfapi/annotations/ModuleWerewolf;') && code.includes('fr/ph1lou/werewolfapi/addons/WereWolfAddon');
  });
  if (!principale) throw new Error(`${jar} n'est pas un addon : aucune classe n'étend WereWolfAddon avec @ModuleWerewolf`);
  return { jar, nom: basename(jar), paquet: principale.entryName.split('/').slice(0, -1).join('.'), addon: true };
}
