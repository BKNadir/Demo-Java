package model;

public enum Carburant {
    ESSENCE("Essence"),
    DIESEL("Diesel"),
    ELECTRIQUE("Électrique"),
    HYBRIDE("Hybride"),
    GPL("GPL"),
    HYDROGENE("Hydrogène"),
    KEROSENE("Kérosène");

    private final String libelle;

    Carburant(String libelle) {
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
