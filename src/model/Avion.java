package model;

import java.util.Map;

public class Avion extends Vehicule {
    private final int altitudeMaxMetres;
    private final int autonomieKm;

    public Avion(Moteur moteur, int nbRoue, String marque, String modele, int nbPlace, int maxSpeed,
                 int annee, double prix, double poids, String couleur, int altitudeMaxMetres, int autonomieKm) {
        super(TypeVehicule.AVION, moteur, nbRoue, marque, modele, nbPlace, maxSpeed, annee, prix, poids, couleur);
        verifier(altitudeMaxMetres > 0 && altitudeMaxMetres <= 25000, "Altitude max invalide (0 à 25000 m)");
        verifier(autonomieKm > 0, "L'autonomie doit être positive");
        this.altitudeMaxMetres = altitudeMaxMetres;
        this.autonomieKm = autonomieKm;
    }

    @Override
    protected void ajouterProprietesSpecifiques(Map<String, String> p) {
        p.put("Altitude max", altitudeMaxMetres + " m");
        p.put("Autonomie", autonomieKm + " km");
    }

    public int getAltitudeMaxMetres() { return altitudeMaxMetres; }
    public int getAutonomieKm() { return autonomieKm; }
}
