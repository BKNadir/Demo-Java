package model;

import java.util.Map;

public class Bateau extends Vehicule {
    private final double longueurMetres;
    private final boolean voile;
    private final String categorie;

    public Bateau(Moteur moteur, String marque, String modele, int nbPlace, int maxSpeed,
                  int annee, double prix, double poids, String couleur,
                  double longueurMetres, boolean voile, String categorie) {
        super(TypeVehicule.BATEAU, moteur, 0, marque, modele, nbPlace, maxSpeed, annee, prix, poids, couleur);
        verifier(moteur != null || voile, "Un bateau doit avoir un moteur ou une voile");
        verifier(longueurMetres > 0 && longueurMetres <= 500, "Longueur invalide (0 à 500 m)");
        this.longueurMetres = longueurMetres;
        this.voile = voile;
        this.categorie = categorie;
    }

    @Override
    protected void ajouterProprietesSpecifiques(Map<String, String> p) {
        p.put("Longueur", longueurMetres + " m");
        p.put("Voile", voile ? "Oui" : "Non");
        p.put("Catégorie", categorie);
    }

    public double getLongueurMetres() { return longueurMetres; }
    public boolean hasVoile() { return voile; }
    public String getCategorie() { return categorie; }
}
