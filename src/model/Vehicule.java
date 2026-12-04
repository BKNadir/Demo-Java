package model;

import java.time.Year;
import java.util.LinkedHashMap;
import java.util.Map;

public abstract class Vehicule {
    private int id;
    private final TypeVehicule type;
    private Moteur moteur;
    private final int nbRoue;
    private String marque;
    private String modele;
    private final int nbPlace;
    private int maxSpeed;
    private final int annee;
    private double prix;
    private final double poids;
    private String couleur;

    protected Vehicule(TypeVehicule type, Moteur moteur, int nbRoue, String marque, String modele, int nbPlace,
                       int maxSpeed, int annee, double prix, double poids, String couleur) {
        verifier(marque != null && !marque.isBlank(), "La marque est obligatoire");
        verifier(modele != null && !modele.isBlank(), "Le modèle est obligatoire");
        verifier(nbRoue >= type.getRouesMin() && nbRoue <= type.getRouesMax(),
                "Ce n'est pas un(e) " + type + " : nombre de roues attendu "
                        + intervalle(type.getRouesMin(), type.getRouesMax()));
        verifier(nbPlace >= type.getPlacesMin() && nbPlace <= type.getPlacesMax(),
                "Ce n'est pas un(e) " + type + " : nombre de places attendu "
                        + intervalle(type.getPlacesMin(), type.getPlacesMax()));
        verifier(!type.isMoteurObligatoire() || moteur != null, "Un(e) " + type + " doit avoir un moteur");
        verifier(maxSpeed > 0, "La vitesse maximale doit être positive");
        verifier(annee >= 1800 && annee <= Year.now().getValue() + 1, "Année invalide");
        verifier(prix >= 0, "Le prix ne peut pas être négatif");
        verifier(poids > 0, "Le poids doit être positif");

        this.type = type;
        this.moteur = moteur;
        this.nbRoue = nbRoue;
        this.marque = marque;
        this.modele = modele;
        this.nbPlace = nbPlace;
        this.maxSpeed = maxSpeed;
        this.annee = annee;
        this.prix = prix;
        this.poids = poids;
        this.couleur = couleur;
    }

    protected static void verifier(boolean condition, String messageErreur) {
        if (!condition) throw new IllegalArgumentException(messageErreur);
    }

    private static String intervalle(int min, int max) {
        return min == max ? String.valueOf(min) : "entre " + min + " et " + max;
    }

    /** Propriétés propres au type (nombre de portes, longueur...), à remplir par chaque sous-classe. */
    protected abstract void ajouterProprietesSpecifiques(Map<String, String> proprietes);

    public final Map<String, String> getProprietesSpecifiques() {
        Map<String, String> proprietes = new LinkedHashMap<>();
        ajouterProprietesSpecifiques(proprietes);
        return proprietes;
    }

    public Map<String, String> getProprietes() {
        Map<String, String> p = new LinkedHashMap<>();
        p.put("N°", String.valueOf(id));
        p.put("Type", type.toString());
        p.put("Milieu", type.getMilieu().toString());
        p.put("Marque", marque);
        p.put("Modèle", modele);
        p.put("Année", String.valueOf(annee));
        p.put("Couleur", couleur);
        p.put("Prix", String.format("%.0f EUR", prix));
        p.put("Poids", String.format("%.0f kg", poids));
        p.put("Roues", String.valueOf(nbRoue));
        p.put("Places", String.valueOf(nbPlace));
        p.put("Vitesse max", maxSpeed + " km/h");
        p.put("Moteur", moteur == null ? "Aucun" : moteur.toString());
        p.putAll(getProprietesSpecifiques());
        return p;
    }

    public String getDescriptionDetaillee() {
        StringBuilder sb = new StringBuilder();
        getProprietes().forEach((cle, valeur) -> sb.append(String.format("  %-22s : %s%n", cle, valeur)));
        return sb.toString();
    }

    public String getNomCourt() {
        return "#" + id + " " + marque + " " + modele;
    }

    public int getPuissance() {
        return moteur == null ? 0 : moteur.getNbChevaux();
    }

    /** Puissance en chevaux par tonne. */
    public double getRapportPuissancePoids() {
        return getPuissance() / (poids / 1000.0);
    }

    public boolean isCanFly() {
        return type.getMilieu() == Milieu.AERIEN;
    }

    void setId(int id) {
        this.id = id;
    }

    public int getId() { return id; }
    public TypeVehicule getType() { return type; }
    public Moteur getMoteur() { return moteur; }
    public int getNbRoue() { return nbRoue; }
    public String getMarque() { return marque; }
    public String getModele() { return modele; }
    public int getNbPlace() { return nbPlace; }
    public int getMaxSpeed() { return maxSpeed; }
    public int getAnnee() { return annee; }
    public double getPrix() { return prix; }
    public double getPoids() { return poids; }
    public String getCouleur() { return couleur; }

    public void setMarque(String marque) { this.marque = marque; }
    public void setModele(String modele) { this.modele = modele; }
    public void setPrix(double prix) { this.prix = prix; }
    public void setCouleur(String couleur) { this.couleur = couleur; }

    @Override
    public String toString() {
        return String.format("#%-3d %-12s %s %s (%d) - %d places, %d km/h, %s, %.0f EUR",
                id, type, marque, modele, annee, nbPlace, maxSpeed,
                moteur == null ? "sans moteur" : getPuissance() + " ch", prix);
    }
}
