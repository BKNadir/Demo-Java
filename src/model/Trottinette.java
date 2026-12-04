package model;

import java.util.Map;

public class Trottinette extends Vehicule {
    private final int autonomieKm;
    private final boolean pliable;

    public Trottinette(Moteur moteur, int nbRoue, String marque, String modele, int maxSpeed,
                       int annee, double prix, double poids, String couleur, int autonomieKm, boolean pliable) {
        super(TypeVehicule.TROTTINETTE, moteur, nbRoue, marque, modele, 1, maxSpeed, annee, prix, poids, couleur);
        verifier(moteur == null || moteur.getCarburant() == Carburant.ELECTRIQUE,
                "Une trottinette ne peut avoir qu'un moteur électrique");
        verifier(autonomieKm >= 0, "L'autonomie ne peut pas être négative");
        this.autonomieKm = moteur == null ? 0 : autonomieKm;
        this.pliable = pliable;
    }

    @Override
    protected void ajouterProprietesSpecifiques(Map<String, String> p) {
        p.put("Électrique", getMoteur() != null ? "Oui" : "Non");
        if (getMoteur() != null) p.put("Autonomie", autonomieKm + " km");
        p.put("Pliable", pliable ? "Oui" : "Non");
    }

    public int getAutonomieKm() { return autonomieKm; }
    public boolean isPliable() { return pliable; }
}
