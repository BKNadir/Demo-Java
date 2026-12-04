package model;

import java.util.Map;

public class Bus extends Vehicule {
    private final boolean aEtage;
    private final boolean accessiblePMR;

    public Bus(Moteur moteur, int nbRoue, String marque, String modele, int nbPlace, int maxSpeed,
               int annee, double prix, double poids, String couleur, boolean aEtage, boolean accessiblePMR) {
        super(TypeVehicule.BUS, moteur, nbRoue, marque, modele, nbPlace, maxSpeed, annee, prix, poids, couleur);
        this.aEtage = aEtage;
        this.accessiblePMR = accessiblePMR;
    }

    @Override
    protected void ajouterProprietesSpecifiques(Map<String, String> p) {
        p.put("Impériale (étage)", aEtage ? "Oui" : "Non");
        p.put("Accessible PMR", accessiblePMR ? "Oui" : "Non");
    }

    public boolean hasEtage() { return aEtage; }
    public boolean isAccessiblePMR() { return accessiblePMR; }
}
