import app.Menu;
import controller.VehiculeController;
import model.*;
import view.FenetrePrincipale;

import javax.swing.*;

/**
 * Point d'entrée.
 * - Sans argument : interface graphique (Swing).
 * - Avec l'argument "console" : menu en mode texte.
 */
public class Main {
    public static void main(String[] args) {
        Garage garage = new Garage();          // Modèle
        chargerExemples(garage);

        if (args.length > 0 && args[0].equalsIgnoreCase("console")) {
            new Menu(garage).lancer();
            return;
        }

        VehiculeController controleur = new VehiculeController(garage);   // Contrôleur
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // on garde l'apparence Swing par défaut
            }
            FenetrePrincipale fenetre = new FenetrePrincipale(controleur);   // Vue
            garage.ajouterObservateur(fenetre::rafraichir);  // la vue se met à jour quand le modèle change
            fenetre.setVisible(true);
        });
    }

    /** Quelques véhicules déjà enregistrés au démarrage, pour pouvoir tester tout de suite. */
    private static void chargerExemples(Garage garage) {
        Moteur m1 = new Moteur("200 Ch AMG", "Mercedes", 200, Carburant.DIESEL);
        Moteur m2 = new Moteur("300 Ch AMG", "Mercedes", 300, Carburant.ESSENCE);
        Moteur m3 = new Moteur("500 Ch Diesel", "Scania", 500, Carburant.DIESEL);
        Moteur m4 = new Moteur("Reacteur a Kerosene", "Airbus", 2000, Carburant.KEROSENE);
        Moteur m5 = new Moteur("CP2", "Yamaha", 73, Carburant.ESSENCE);
        Moteur m6 = new Moteur("D6", "Volvo Penta", 300, Carburant.DIESEL);

        garage.ajouter(new Voiture(m2, "Mercedes", "AMG classe C coupe", 5, 320, 2022, 75000, 1700, "Gris", 2, "Coupé"));
        garage.ajouter(new Voiture(m1, "Mercedes", "classe V", 8, 280, 2021, 65000, 2300, "Noir", 5, "Monospace"));
        garage.ajouter(new Camion(m3, 10, "Scania", "R500", 2, 140, 2020, 120000, 12000, "Blanc", 25, true));
        garage.ajouter(new Avion(m4, 20, "Airbus", "A330", 200, 1800, 2015, 238000000, 120000, "Blanc", 12500, 13400));
        garage.ajouter(new Moto(m5, 2, "Yamaha", "MT-07", 2, 214, 2023, 7500, 184, "Bleu", 689, "Roadster"));
        garage.ajouter(new Velo(null, 2, "Decathlon", "Riverside 500", 1, 35, 2023, 450, 14, "Vert", 9, "VTC"));
        garage.ajouter(new Bateau(m6, "Beneteau", "Antares 9", 8, 60, 2021, 150000, 4000, "Blanc", 9.2, false, "Bateau à moteur"));
    }
}
