package model;

import java.util.Map;

public class Camion extends Vehicule {
    private final double chargeUtileTonnes;
    private final boolean remorque;

    public Camion(Moteur moteur, int nbRoue, String marque, String modele, int nbPlace, int maxSpeed,
                  int annee, double prix, double poids, String couleur, double chargeUtileTonnes, boolean remorque) {
        super(TypeVehicule.CAMION, moteur, nbRoue, marque, modele, nbPlace, maxSpeed, annee, prix, poids, couleur);
        verifier(chargeUtileTonnes > 0 && chargeUtileTonnes <= 100, "Charge utile invalide (0 à 100 tonnes)");
        this.chargeUtileTonnes = chargeUtileTonnes;
        this.remorque = remorque;
    }

    @Override
    protected void ajouterProprietesSpecifiques(Map<String, String> p) {
        p.put("Charge utile", chargeUtileTonnes + " t");
        p.put("Remorque", remorque ? "Oui" : "Non");
    }

    public double getChargeUtileTonnes() { return chargeUtileTonnes; }
    public boolean hasRemorque() { return remorque; }
}
