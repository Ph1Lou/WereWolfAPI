package fr.ph1lou.werewolftestkit;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;
import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;

/**
 * Ce que les bots ont lu dans le chat. Seul le lanceur le sait : on le lui demande
 * par la console, et il répond avec la commande « testkit lu ».
 */
final class Messages {

    private final BiConsumer<String, String> signaler;
    private final Map<String, CompletableFuture<String>> demandes = new ConcurrentHashMap<>();
    private final AtomicInteger numero = new AtomicInteger();

    Messages(BiConsumer<String, String> signaler) {
        this.signaler = signaler;
    }

    void repondre(String id, String reponse) {
        CompletableFuture<String> demande = this.demandes.remove(id);
        if (demande != null) {
            demande.complete(reponse);
        }
    }

    /**
     * @return le message le plus récent qui correspond à la traduction, ou null
     */
    String chercher(String joueur, String traduction) {
        String id = String.valueOf(this.numero.incrementAndGet());
        CompletableFuture<String> demande = new CompletableFuture<>();
        this.demandes.put(id, demande);
        this.signaler.accept("LIRE", id + "|" + joueur + "|" + coder(motif(traduction)));
        try {
            String reponse = demande.get(30, TimeUnit.SECONDS);
            return reponse.equals("-") ? null : new String(Base64.getDecoder().decode(reponse), StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new IllegalStateException("Le lanceur ne répond pas", e);
        }
    }

    String attendre(String joueur, String cle, String traduction, int secondes) {
        long limite = System.nanoTime() + TimeUnit.SECONDS.toNanos(secondes);
        while (true) {
            String message = this.chercher(joueur, traduction);
            if (message != null) {
                return message;
            }
            if (System.nanoTime() > limite) {
                throw new AssertionError(joueur + " n'a pas reçu le message " + cle);
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    /**
     * Expression régulière qui accepte n'importe quelle valeur à la place des &variables&.
     * Les anciennes versions coupent les messages à chaque ligne : on cherche la plus longue.
     */
    private static String motif(String traduction) {
        String ligne = Arrays.stream(traduction.replaceAll("§.", "").split("\n"))
                .max(Comparator.comparingInt(l -> l.replaceAll("&\\w+&", "").trim().length()))
                .orElse("").trim();
        StringBuilder motif = new StringBuilder();
        for (String morceau : ligne.split("&\\w+&", -1)) {
            motif.append(motif.length() == 0 ? "" : "[\\s\\S]*?")
                    .append(morceau.replaceAll("[-\\[\\]{}()*+?.,\\\\^$|#/]", "\\\\$0").replaceAll("\\s+", "\\\\s+"));
        }
        return motif.toString();
    }

    private static String coder(String texte) {
        return Base64.getEncoder().encodeToString(texte.getBytes(StandardCharsets.UTF_8));
    }
}
