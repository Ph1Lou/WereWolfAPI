/** Version de Java à utiliser pour construire et lancer Spigot. */
export function javaPour(version) {
  const [majeur, mineur = 0, patch = 0] = version.split('.').map(Number);
  if ([majeur, mineur, patch].some(Number.isNaN)) throw new Error(`Version de Minecraft invalide : ${version}`);
  if (majeur >= 26) return 25;
  if (majeur !== 1) throw new Error(`Version de Minecraft invalide : ${version}`);
  if (mineur <= 16) return 8;
  if (mineur < 20 || (mineur === 20 && patch < 5)) return 17;
  return 21;
}
