package controller;

import model.TypeVehicule;

import java.util.List;

/** Les champs propres à chaque type de véhicule, affichés dans le formulaire d'ajout. */
public enum ChampSpecifique {
    PORTES("Nombre de portes (2-5)", false),
    CARROSSERIE("Carrosserie (berline, SUV...)", false),
    CYLINDREE("Cylindrée en cm3 (0 si électrique)", false),
    CATEGORIE("Catégorie", false),
    VITESSES("Nombre de vitesses (1-30)", false),
    AUTONOMIE("Autonomie (km)", false),
    PLIABLE("Pliable", true),
    CHARGE_UTILE("Charge utile (tonnes)", false),
    REMORQUE("Avec remorque", true),
    ETAGE("Bus à étage (impériale)", true),
    PMR("Accessible PMR", true),
    LONGUEUR("Longueur (m)", false),
    VOILE("A une voile", true),
    ALTITUDE("Altitude max (m)", false),
    PALES("Nombre de pales (2-8)", false);

    private final String libelle;
    private final boolean booleen;

    ChampSpecifique(String libelle, boolean booleen) {
        this.libelle = libelle;
        this.booleen = booleen;
    }

    public String getLibelle() { return libelle; }

    /** true = case à cocher, false = zone de texte. */
    public boolean isBooleen() { return booleen; }

    public static List<ChampSpecifique> pour(TypeVehicule type) {
        return switch (type) {
            case VOITURE -> List.of(PORTES, CARROSSERIE);
            case MOTO -> List.of(CYLINDREE, CATEGORIE);
            case VELO -> List.of(VITESSES, CATEGORIE);
            case TROTTINETTE -> List.of(AUTONOMIE, PLIABLE);
            case CAMION -> List.of(CHARGE_UTILE, REMORQUE);
            case BUS -> List.of(ETAGE, PMR);
            case BATEAU -> List.of(LONGUEUR, VOILE, CATEGORIE);
            case AVION -> List.of(ALTITUDE, AUTONOMIE);
            case HELICOPTERE -> List.of(PALES, ALTITUDE);
        };
    }
}
