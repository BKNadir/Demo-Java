package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Résultat de la comparaison de deux véhicules (utilisé par la console et par l'interface graphique). */
public class Comparaison {

    /**
     * Une ligne du tableau de comparaison.
     * gagnant : 1 si A est meilleur, -1 si B est meilleur, 0 si égalité ou caractéristique non chiffrée.
     */
    public record Ligne(String libelle, String valeurA, String valeurB, int gagnant, boolean chiffree) {
    }

    private final Vehicule a;
    private final Vehicule b;
    private final List<Ligne> lignes = new ArrayList<>();
    private int scoreA;
    private int scoreB;

    public Comparaison(Vehicule a, Vehicule b) {
        this.a = a;
        this.b = b;

        for (Critere c : Critere.values()) {
            int gagnant = Integer.signum(c.comparer(a, b));
            if (gagnant > 0) scoreA++;
            if (gagnant < 0) scoreB++;
            lignes.add(new Ligne(c.getLibelle(), c.formater(a), c.formater(b), gagnant, true));
        }

        ajouterInfo("Type", a.getType().toString(), b.getType().toString());
        ajouterInfo("Milieu", a.getType().getMilieu().toString(), b.getType().getMilieu().toString());
        ajouterInfo("Carburant", carburant(a), carburant(b));
        Map<String, String> specA = a.getProprietesSpecifiques();
        Map<String, String> specB = b.getProprietesSpecifiques();
        Set<String> cles = new LinkedHashSet<>(specA.keySet());
        cles.addAll(specB.keySet());
        for (String cle : cles) {
            ajouterInfo(cle, specA.getOrDefault(cle, "-"), specB.getOrDefault(cle, "-"));
        }
    }

    private void ajouterInfo(String libelle, String valeurA, String valeurB) {
        lignes.add(new Ligne(libelle, valeurA, valeurB, 0, false));
    }

    private static String carburant(Vehicule v) {
        return v.getMoteur() == null ? "-" : v.getMoteur().getCarburant().toString();
    }

    /** Le véhicule qui gagne le plus de critères, ou null en cas d'égalité. */
    public Vehicule getVainqueur() {
        if (scoreA == scoreB) return null;
        return scoreA > scoreB ? a : b;
    }

    public Vehicule getA() { return a; }
    public Vehicule getB() { return b; }
    public int getScoreA() { return scoreA; }
    public int getScoreB() { return scoreB; }
    public List<Ligne> getLignes() { return Collections.unmodifiableList(lignes); }
}
