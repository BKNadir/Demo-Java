package model;

public enum Milieu {
    TERRESTRE("Terrestre"),
    AQUATIQUE("Aquatique"),
    AERIEN("Aérien");

    private final String libelle;

    Milieu(String libelle) {
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
