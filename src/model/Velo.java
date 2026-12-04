package model;

import java.util.Map;

public class Velo extends Vehicule {
    private final int nbVitesses;
    private final String categorie;

    public Velo(Moteur moteur, int nbRoue, String marque, String modele, int nbPlace, int maxSpeed,
                int annee, double prix, double poids, String couleur, int nbVitesses, String categorie) {
        super(TypeVehicule.VELO, moteur, nbRoue, marque, modele, nbPlace, maxSpeed, annee, prix, poids, couleur);
        verifier(moteur == null || moteur.getCarburant() == Carburant.ELECTRIQUE,
                "Un vélo ne peut avoir qu'une assistance électrique");
        verifier(nbVitesses >= 1 && nbVitesses <= 30, "Un vélo a entre 1 et 30 vitesses");
        this.nbVitesses = nbVitesses;
        this.categorie = categorie;
    }

    @Override
    protected void ajouterProprietesSpecifiques(Map<String, String> p) {
        p.put("Électrique", getMoteur() != null ? "Oui" : "Non");
        p.put("Vitesses", String.valueOf(nbVitesses));
        p.put("Catégorie", categorie);
    }

    public int getNbVitesses() { return nbVitesses; }
    public String getCategorie() { return categorie; }
}
