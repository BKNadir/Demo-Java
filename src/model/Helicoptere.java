package model;

import java.util.Map;

public class Helicoptere extends Vehicule {
    private final int nbPales;
    private final int altitudeMaxMetres;

    public Helicoptere(Moteur moteur, int nbRoue, String marque, String modele, int nbPlace, int maxSpeed,
                       int annee, double prix, double poids, String couleur, int nbPales, int altitudeMaxMetres) {
        super(TypeVehicule.HELICOPTERE, moteur, nbRoue, marque, modele, nbPlace, maxSpeed, annee, prix, poids, couleur);
        verifier(nbPales >= 2 && nbPales <= 8, "Un hélicoptère a entre 2 et 8 pales");
        verifier(altitudeMaxMetres > 0 && altitudeMaxMetres <= 10000, "Altitude max invalide (0 à 10000 m)");
        this.nbPales = nbPales;
        this.altitudeMaxMetres = altitudeMaxMetres;
    }

    @Override
    protected void ajouterProprietesSpecifiques(Map<String, String> p) {
        p.put("Pales", String.valueOf(nbPales));
        p.put("Altitude max", altitudeMaxMetres + " m");
    }

    public int getNbPales() { return nbPales; }
    public int getAltitudeMaxMetres() { return altitudeMaxMetres; }
}
