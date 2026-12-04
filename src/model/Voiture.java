package model;

import java.util.Map;

public class Voiture extends Vehicule {
    private final int nbPortes;
    private final String carrosserie;

    public Voiture(Moteur moteur, String marque, String modele, int nbPlace, int maxSpeed,
                   int annee, double prix, double poids, String couleur, int nbPortes, String carrosserie) {
        super(TypeVehicule.VOITURE, moteur, 4, marque, modele, nbPlace, maxSpeed, annee, prix, poids, couleur);
        verifier(nbPortes >= 2 && nbPortes <= 5, "Une voiture a entre 2 et 5 portes");
        this.nbPortes = nbPortes;
        this.carrosserie = carrosserie;
    }

    @Override
    protected void ajouterProprietesSpecifiques(Map<String, String> p) {
        p.put("Portes", String.valueOf(nbPortes));
        p.put("Carrosserie", carrosserie);
    }

    public int getNbPortes() { return nbPortes; }
    public String getCarrosserie() { return carrosserie; }
}
