package model;

import java.util.Map;

public class Moto extends Vehicule {
    private final int cylindree;
    private final String categorie;

    public Moto(Moteur moteur, int nbRoue, String marque, String modele, int nbPlace, int maxSpeed,
                int annee, double prix, double poids, String couleur, int cylindree, String categorie) {
        super(TypeVehicule.MOTO, moteur, nbRoue, marque, modele, nbPlace, maxSpeed, annee, prix, poids, couleur);
        verifier(cylindree >= 0 && cylindree <= 3000, "Cylindrée invalide (0 à 3000 cm3, 0 si électrique)");
        this.cylindree = cylindree;
        this.categorie = categorie;
    }

    @Override
    protected void ajouterProprietesSpecifiques(Map<String, String> p) {
        p.put("Cylindrée", cylindree + " cm3");
        p.put("Catégorie", categorie);
    }

    public int getCylindree() { return cylindree; }
    public String getCategorie() { return categorie; }
}
