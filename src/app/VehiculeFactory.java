package app;

import model.*;

import java.time.Year;

/** Pose les questions nécessaires et crée le véhicule du type choisi. */
public class VehiculeFactory {
    private final Saisie s;

    public VehiculeFactory(Saisie saisie) {
        this.s = saisie;
    }

    /** @throws IllegalArgumentException si les valeurs saisies ne respectent pas les règles du type */
    public Vehicule creer() {
        TypeVehicule type = s.choisir("Type de véhicule", TypeVehicule.values());

        System.out.println("\n-- Caractéristiques générales --");
        String marque = s.lireTexte("Marque");
        String modele = s.lireTexte("Modèle");
        int annee = s.lireInt("Année de fabrication", 1800, Year.now().getValue() + 1);
        String couleur = s.lireTexte("Couleur");
        double prix = s.lireDouble("Prix (EUR)", 0, 1e11);
        double poids = s.lireDouble("Poids (kg)", 1, 1e7);
        int nbRoue = type.getRouesMin() == type.getRouesMax()
                ? type.getRouesMin()
                : s.lireInt("Nombre de roues", type.getRouesMin(), type.getRouesMax());
        int nbPlace = type.getPlacesMin() == type.getPlacesMax()
                ? type.getPlacesMin()
                : s.lireInt("Nombre de places", type.getPlacesMin(), type.getPlacesMax());
        int vitesse = s.lireInt("Vitesse maximale (km/h)", 1, 5000);

        Moteur moteur = lireMoteur(type);

        System.out.println("\n-- Caractéristiques spécifiques (" + type + ") --");
        switch (type) {
            case VOITURE: {
                int portes = s.lireInt("Nombre de portes", 2, 5);
                String carrosserie = s.lireTexte("Carrosserie (berline, SUV, coupé, break...)");
                return new Voiture(moteur, marque, modele, nbPlace, vitesse, annee, prix, poids, couleur,
                        portes, carrosserie);
            }
            case MOTO: {
                int cylindree = s.lireInt("Cylindrée en cm3 (0 si électrique)", 0, 3000);
                String categorie = s.lireTexte("Catégorie (roadster, sportive, trail, scooter...)");
                return new Moto(moteur, nbRoue, marque, modele, nbPlace, vitesse, annee, prix, poids, couleur,
                        cylindree, categorie);
            }
            case VELO: {
                int vitesses = s.lireInt("Nombre de vitesses", 1, 30);
                String categorie = s.lireTexte("Catégorie (VTT, route, ville, BMX...)");
                return new Velo(moteur, nbRoue, marque, modele, nbPlace, vitesse, annee, prix, poids, couleur,
                        vitesses, categorie);
            }
            case TROTTINETTE: {
                int autonomie = moteur == null ? 0 : s.lireInt("Autonomie (km)", 1, 300);
                boolean pliable = s.lireOuiNon("Pliable ?");
                return new Trottinette(moteur, nbRoue, marque, modele, vitesse, annee, prix, poids, couleur,
                        autonomie, pliable);
            }
            case CAMION: {
                double charge = s.lireDouble("Charge utile (tonnes)", 0.1, 100);
                boolean remorque = s.lireOuiNon("Avec remorque ?");
                return new Camion(moteur, nbRoue, marque, modele, nbPlace, vitesse, annee, prix, poids, couleur,
                        charge, remorque);
            }
            case BUS: {
                boolean etage = s.lireOuiNon("Bus à étage (impériale) ?");
                boolean pmr = s.lireOuiNon("Accessible aux personnes à mobilité réduite ?");
                return new Bus(moteur, nbRoue, marque, modele, nbPlace, vitesse, annee, prix, poids, couleur,
                        etage, pmr);
            }
            case BATEAU: {
                double longueur = s.lireDouble("Longueur (m)", 0.5, 500);
                boolean voile = s.lireOuiNon("A une voile ?");
                String categorie = s.lireTexte("Catégorie (voilier, yacht, pêche, jet-ski...)");
                return new Bateau(moteur, marque, modele, nbPlace, vitesse, annee, prix, poids, couleur,
                        longueur, voile, categorie);
            }
            case AVION: {
                int altitude = s.lireInt("Altitude max (m)", 1, 25000);
                int autonomie = s.lireInt("Autonomie (km)", 1, 30000);
                return new Avion(moteur, nbRoue, marque, modele, nbPlace, vitesse, annee, prix, poids, couleur,
                        altitude, autonomie);
            }
            case HELICOPTERE: {
                int pales = s.lireInt("Nombre de pales", 2, 8);
                int altitude = s.lireInt("Altitude max (m)", 1, 10000);
                return new Helicoptere(moteur, nbRoue, marque, modele, nbPlace, vitesse, annee, prix, poids,
                        couleur, pales, altitude);
            }
            default:
                throw new IllegalStateException("Type non géré : " + type);
        }
    }

    private Moteur lireMoteur(TypeVehicule type) {
        boolean electriqueUniquement = type == TypeVehicule.VELO || type == TypeVehicule.TROTTINETTE;
        if (!type.isMoteurObligatoire()) {
            String question = electriqueUniquement ? "Électrique ?" : "Le véhicule a-t-il un moteur ?";
            if (!s.lireOuiNon(question)) return null;
        }
        System.out.println("\n-- Moteur --");
        String modele = s.lireTexte("Modèle du moteur");
        String marque = s.lireTexte("Marque du moteur");
        int chevaux = s.lireInt("Puissance (ch)", 1, 200000);
        Carburant carburant = electriqueUniquement
                ? Carburant.ELECTRIQUE
                : s.choisir("Carburant", Carburant.values());
        return new Moteur(modele, marque, chevaux, carburant);
    }
}
