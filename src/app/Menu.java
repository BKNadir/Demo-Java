package app;

import model.Garage;
import model.TypeVehicule;
import model.Vehicule;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Menu {
    private final Garage garage;
    private final Saisie saisie = new Saisie();
    private final VehiculeFactory factory = new VehiculeFactory(saisie);

    public Menu(Garage garage) {
        this.garage = garage;
    }

    public void lancer() {
        System.out.println("===== Gestionnaire de véhicules =====");
        try {
            boolean continuer = true;
            while (continuer) {
                System.out.println();
                System.out.println("1. Ajouter un véhicule");
                System.out.println("2. Lister les véhicules");
                System.out.println("3. Voir le détail d'un véhicule");
                System.out.println("4. Comparer deux véhicules");
                System.out.println("5. Classer les véhicules selon un critère");
                System.out.println("6. Filtrer par type");
                System.out.println("7. Supprimer un véhicule");
                System.out.println("0. Quitter");
                int choix = saisie.lireInt("Votre choix", 0, 7);
                System.out.println();
                switch (choix) {
                    case 1 -> ajouter();
                    case 2 -> afficher(garage.getVehicules());
                    case 3 -> detail();
                    case 4 -> comparer();
                    case 5 -> classer();
                    case 6 -> filtrer();
                    case 7 -> supprimer();
                    default -> continuer = false;
                }
            }
        } catch (Saisie.FinDeSaisieException e) {
            System.out.println();
        }
        System.out.println("Au revoir !");
    }

    private void ajouter() {
        try {
            Vehicule v = garage.ajouter(factory.creer());
            System.out.println("\nVéhicule enregistré : " + v);
        } catch (IllegalArgumentException e) {
            System.out.println("\nImpossible d'enregistrer le véhicule : " + e.getMessage());
        }
    }

    private void afficher(List<Vehicule> vehicules) {
        if (vehicules.isEmpty()) {
            System.out.println("Aucun véhicule.");
            return;
        }
        for (Vehicule v : vehicules) {
            System.out.println(v);
        }
    }

    /** Affiche la liste et demande un numéro. Retourne null si l'utilisateur annule (0). */
    private Vehicule choisirVehicule(String question) {
        afficher(garage.getVehicules());
        while (true) {
            int id = saisie.lireInt(question + " - n° du véhicule, 0 pour annuler", 0, Integer.MAX_VALUE);
            if (id == 0) return null;
            Vehicule v = garage.trouver(id).orElse(null);
            if (v != null) return v;
            System.out.println("  -> Aucun véhicule avec le n° " + id + ".");
        }
    }

    private void detail() {
        if (garage.taille() == 0) {
            System.out.println("Aucun véhicule.");
            return;
        }
        Vehicule v = choisirVehicule("Détail");
        if (v != null) System.out.println("\n" + v.getDescriptionDetaillee());
    }

    private void comparer() {
        if (garage.taille() < 2) {
            System.out.println("Il faut au moins 2 véhicules pour comparer.");
            return;
        }
        Vehicule a = choisirVehicule("Premier véhicule");
        if (a == null) return;
        Vehicule b;
        do {
            b = choisirVehicule("Second véhicule");
            if (b == null) return;
            if (b == a) System.out.println("  -> Choisissez un véhicule différent du premier.");
        } while (b == a);

        String ligne = "-".repeat(90);
        String format = "%-22s | %-24s | %-24s | %s%n";
        System.out.println();
        System.out.printf(format, "Critère", tronquer(a.getNomCourt()), tronquer(b.getNomCourt()), "Meilleur");
        System.out.println(ligne);

        int scoreA = 0, scoreB = 0;
        for (Critere c : Critere.values()) {
            int cmp = c.comparer(a, b);
            String meilleur;
            if (cmp > 0) {
                meilleur = "#" + a.getId();
                scoreA++;
            } else if (cmp < 0) {
                meilleur = "#" + b.getId();
                scoreB++;
            } else {
                meilleur = "égalité";
            }
            System.out.printf(format, c.getLibelle(), c.formater(a), c.formater(b), meilleur);
        }

        // Caractéristiques non chiffrées : type, moteur, puis celles propres à chaque type
        System.out.println(ligne);
        System.out.printf(format, "Type", a.getType(), b.getType(), "");
        System.out.printf(format, "Milieu", a.getType().getMilieu(), b.getType().getMilieu(), "");
        System.out.printf(format, "Carburant", carburant(a), carburant(b), "");
        Map<String, String> specA = a.getProprietesSpecifiques();
        Map<String, String> specB = b.getProprietesSpecifiques();
        Set<String> cles = new LinkedHashSet<>(specA.keySet());
        cles.addAll(specB.keySet());
        for (String cle : cles) {
            System.out.printf(format, cle, tronquer(specA.getOrDefault(cle, "-")),
                    tronquer(specB.getOrDefault(cle, "-")), "");
        }

        System.out.println(ligne);
        System.out.println("Score : " + a.getNomCourt() + " " + scoreA + " - " + scoreB + " " + b.getNomCourt());
        if (scoreA == scoreB) System.out.println("=> Égalité !");
        else System.out.println("=> Avantage : " + (scoreA > scoreB ? a : b).getNomCourt());
    }

    private void classer() {
        if (garage.taille() == 0) {
            System.out.println("Aucun véhicule.");
            return;
        }
        Critere critere = saisie.choisir("Critère de classement", Critere.values());
        List<Vehicule> classement = new ArrayList<>(garage.getVehicules());
        classement.sort((v1, v2) -> critere.comparer(v2, v1)); // le meilleur en premier
        System.out.println("\nClassement par " + critere.getLibelle() + " :");
        for (int i = 0; i < classement.size(); i++) {
            Vehicule v = classement.get(i);
            System.out.printf("%3d. %-35s %s%n", i + 1, tronquer(v.getNomCourt(), 35), critere.formater(v));
        }
    }

    private void filtrer() {
        TypeVehicule type = saisie.choisir("Type", TypeVehicule.values());
        System.out.println();
        afficher(garage.parType(type));
    }

    private void supprimer() {
        if (garage.taille() == 0) {
            System.out.println("Aucun véhicule.");
            return;
        }
        Vehicule v = choisirVehicule("Supprimer");
        if (v != null && saisie.lireOuiNon("Confirmer la suppression de " + v.getNomCourt() + " ?")) {
            garage.supprimer(v.getId());
            System.out.println("Véhicule supprimé.");
        }
    }

    private static String carburant(Vehicule v) {
        return v.getMoteur() == null ? "-" : v.getMoteur().getCarburant().toString();
    }

    private static String tronquer(String texte) {
        return tronquer(texte, 24);
    }

    private static String tronquer(String texte, int max) {
        return texte.length() <= max ? texte : texte.substring(0, max - 1) + ".";
    }
}
