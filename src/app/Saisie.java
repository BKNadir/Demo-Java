package app;

import java.util.Scanner;

/** Lecture des saisies clavier avec contrôle des valeurs (on redemande tant que c'est invalide). */
public class Saisie {

    /** Levée quand l'entrée standard est fermée (Ctrl+D / Ctrl+Z). */
    public static class FinDeSaisieException extends RuntimeException {
    }

    private final Scanner scanner = new Scanner(System.in);

    private String lireLigne(String question) {
        System.out.print(question + " : ");
        if (!scanner.hasNextLine()) throw new FinDeSaisieException();
        return scanner.nextLine().trim();
    }

    public String lireTexte(String question) {
        while (true) {
            String texte = lireLigne(question);
            if (!texte.isEmpty()) return texte;
            System.out.println("  -> Valeur obligatoire.");
        }
    }

    public int lireInt(String question, int min, int max) {
        while (true) {
            String bornes = max == Integer.MAX_VALUE ? "" : " (" + min + "-" + max + ")";
            String texte = lireLigne(question + bornes);
            try {
                int valeur = Integer.parseInt(texte);
                if (valeur >= min && valeur <= max) return valeur;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("  -> Entrez un nombre entier entre " + min + " et " + max + ".");
        }
    }

    public double lireDouble(String question, double min, double max) {
        while (true) {
            String texte = lireLigne(question).replace(',', '.');
            try {
                double valeur = Double.parseDouble(texte);
                if (valeur >= min && valeur <= max) return valeur;
            } catch (NumberFormatException ignored) {
            }
            System.out.printf("  -> Entrez un nombre entre %.0f et %.0f.%n", min, max);
        }
    }

    public boolean lireOuiNon(String question) {
        while (true) {
            String texte = lireLigne(question + " (o/n)").toLowerCase();
            if (texte.equals("o") || texte.equals("oui")) return true;
            if (texte.equals("n") || texte.equals("non")) return false;
            System.out.println("  -> Répondez par o ou n.");
        }
    }

    public <T> T choisir(String titre, T[] options) {
        System.out.println(titre + " :");
        for (int i = 0; i < options.length; i++) {
            System.out.println("  " + (i + 1) + ". " + options[i]);
        }
        return options[lireInt("Votre choix", 1, options.length) - 1];
    }
}
