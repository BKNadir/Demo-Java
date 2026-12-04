package model;

/**
 * Chaque type de véhicule avec ses règles : milieu, nombre de roues et de places autorisés,
 * et si le moteur est obligatoire.
 */
public enum TypeVehicule {
    //            libellé         milieu              roues    places   moteur obligatoire
    VOITURE("Voiture", Milieu.TERRESTRE, 4, 4, 1, 9, true),
    MOTO("Moto", Milieu.TERRESTRE, 2, 3, 1, 2, true),
    VELO("Vélo", Milieu.TERRESTRE, 1, 3, 1, 3, false),
    TROTTINETTE("Trottinette", Milieu.TERRESTRE, 2, 3, 1, 1, false),
    CAMION("Camion", Milieu.TERRESTRE, 4, 18, 1, 3, true),
    BUS("Bus", Milieu.TERRESTRE, 4, 10, 9, 300, true),
    BATEAU("Bateau", Milieu.AQUATIQUE, 0, 0, 1, 5000, false),
    AVION("Avion", Milieu.AERIEN, 3, 40, 1, 900, true),
    HELICOPTERE("Hélicoptère", Milieu.AERIEN, 0, 4, 1, 30, true);

    private final String libelle;
    private final Milieu milieu;
    private final int rouesMin;
    private final int rouesMax;
    private final int placesMin;
    private final int placesMax;
    private final boolean moteurObligatoire;

    TypeVehicule(String libelle, Milieu milieu, int rouesMin, int rouesMax,
                 int placesMin, int placesMax, boolean moteurObligatoire) {
        this.libelle = libelle;
        this.milieu = milieu;
        this.rouesMin = rouesMin;
        this.rouesMax = rouesMax;
        this.placesMin = placesMin;
        this.placesMax = placesMax;
        this.moteurObligatoire = moteurObligatoire;
    }

    public Milieu getMilieu() { return milieu; }
    public int getRouesMin() { return rouesMin; }
    public int getRouesMax() { return rouesMax; }
    public int getPlacesMin() { return placesMin; }
    public int getPlacesMax() { return placesMax; }
    public boolean isMoteurObligatoire() { return moteurObligatoire; }

    @Override
    public String toString() {
        return libelle;
    }
}
