package controller;

import model.*;

import java.util.ArrayList;
import java.util.List;

/** Fait le lien entre la vue et le modèle : vérifie les saisies et appelle le garage. */
public class VehiculeController {
    private final Garage garage;

    public VehiculeController(Garage garage) {
        this.garage = garage;
    }

    /**
     * @param filtre type à afficher, ou null pour tous
     * @param tri    critère de classement (le meilleur en premier), ou null pour l'ordre d'ajout
     */
    public List<Vehicule> getVehicules(TypeVehicule filtre, Critere tri) {
        List<Vehicule> liste = new ArrayList<>(filtre == null ? garage.getVehicules() : garage.parType(filtre));
        if (tri != null) liste.sort((v1, v2) -> tri.comparer(v2, v1));
        return liste;
    }

    public int getNombreTotal() {
        return garage.taille();
    }

    public void supprimer(Vehicule vehicule) {
        garage.supprimer(vehicule.getId());
    }

    public Comparaison comparer(Vehicule a, Vehicule b) {
        if (a == b) throw new IllegalArgumentException("Choisissez deux véhicules différents");
        return new Comparaison(a, b);
    }

    /**
     * Crée le véhicule à partir des valeurs du formulaire et l'ajoute au garage.
     *
     * @throws IllegalArgumentException avec un message lisible si une valeur est invalide
     */
    public Vehicule ajouter(SaisieVehicule s) {
        TypeVehicule type = s.type;
        String marque = texte(s.marque, "Marque");
        String modele = texte(s.modele, "Modèle");
        int annee = entier(s.annee, "Année");
        String couleur = texte(s.couleur, "Couleur");
        double prix = decimal(s.prix, "Prix");
        double poids = decimal(s.poids, "Poids");
        int nbRoue = type.getRouesMin() == type.getRouesMax() ? type.getRouesMin() : entier(s.nbRoue, "Roues");
        int nbPlace = type.getPlacesMin() == type.getPlacesMax() ? type.getPlacesMin() : entier(s.nbPlace, "Places");
        int vitesse = entier(s.vitesse, "Vitesse max");
        Moteur moteur = lireMoteur(s);

        Vehicule vehicule = switch (type) {
            case VOITURE -> new Voiture(moteur, marque, modele, nbPlace, vitesse, annee, prix, poids, couleur,
                    entier(s, ChampSpecifique.PORTES), texte(s, ChampSpecifique.CARROSSERIE));
            case MOTO -> new Moto(moteur, nbRoue, marque, modele, nbPlace, vitesse, annee, prix, poids, couleur,
                    entier(s, ChampSpecifique.CYLINDREE), texte(s, ChampSpecifique.CATEGORIE));
            case VELO -> new Velo(moteur, nbRoue, marque, modele, nbPlace, vitesse, annee, prix, poids, couleur,
                    entier(s, ChampSpecifique.VITESSES), texte(s, ChampSpecifique.CATEGORIE));
            case TROTTINETTE -> new Trottinette(moteur, nbRoue, marque, modele, vitesse, annee, prix, poids, couleur,
                    moteur == null ? 0 : entier(s, ChampSpecifique.AUTONOMIE), booleen(s, ChampSpecifique.PLIABLE));
            case CAMION -> new Camion(moteur, nbRoue, marque, modele, nbPlace, vitesse, annee, prix, poids, couleur,
                    decimal(s, ChampSpecifique.CHARGE_UTILE), booleen(s, ChampSpecifique.REMORQUE));
            case BUS -> new Bus(moteur, nbRoue, marque, modele, nbPlace, vitesse, annee, prix, poids, couleur,
                    booleen(s, ChampSpecifique.ETAGE), booleen(s, ChampSpecifique.PMR));
            case BATEAU -> new Bateau(moteur, marque, modele, nbPlace, vitesse, annee, prix, poids, couleur,
                    decimal(s, ChampSpecifique.LONGUEUR), booleen(s, ChampSpecifique.VOILE),
                    texte(s, ChampSpecifique.CATEGORIE));
            case AVION -> new Avion(moteur, nbRoue, marque, modele, nbPlace, vitesse, annee, prix, poids, couleur,
                    entier(s, ChampSpecifique.ALTITUDE), entier(s, ChampSpecifique.AUTONOMIE));
            case HELICOPTERE -> new Helicoptere(moteur, nbRoue, marque, modele, nbPlace, vitesse, annee, prix,
                    poids, couleur, entier(s, ChampSpecifique.PALES), entier(s, ChampSpecifique.ALTITUDE));
        };
        return garage.ajouter(vehicule);
    }

    /** Vélos et trottinettes : seule une motorisation électrique est possible. */
    public static boolean isElectriqueUniquement(TypeVehicule type) {
        return type == TypeVehicule.VELO || type == TypeVehicule.TROTTINETTE;
    }

    private Moteur lireMoteur(SaisieVehicule s) {
        if (!s.type.isMoteurObligatoire() && !s.avecMoteur) return null;
        Carburant carburant = isElectriqueUniquement(s.type) ? Carburant.ELECTRIQUE : s.carburant;
        return new Moteur(texte(s.moteurModele, "Modèle du moteur"), texte(s.moteurMarque, "Marque du moteur"),
                entier(s.moteurChevaux, "Puissance du moteur"), carburant);
    }

    // ---- Conversion des saisies, avec un message clair en cas d'erreur ----

    private static String texte(String valeur, String champ) {
        if (valeur == null || valeur.isBlank()) {
            throw new IllegalArgumentException("Le champ « " + champ + " » est obligatoire");
        }
        return valeur.trim();
    }

    private static int entier(String valeur, String champ) {
        try {
            return Integer.parseInt(texte(valeur, champ));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Le champ « " + champ + " » doit être un nombre entier");
        }
    }

    private static double decimal(String valeur, String champ) {
        try {
            return Double.parseDouble(texte(valeur, champ).replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Le champ « " + champ + " » doit être un nombre");
        }
    }

    private static String texte(SaisieVehicule s, ChampSpecifique champ) {
        return texte(s.specifiques.get(champ), champ.getLibelle());
    }

    private static int entier(SaisieVehicule s, ChampSpecifique champ) {
        return entier(s.specifiques.get(champ), champ.getLibelle());
    }

    private static double decimal(SaisieVehicule s, ChampSpecifique champ) {
        return decimal(s.specifiques.get(champ), champ.getLibelle());
    }

    private static boolean booleen(SaisieVehicule s, ChampSpecifique champ) {
        return Boolean.parseBoolean(s.specifiques.get(champ));
    }
}
