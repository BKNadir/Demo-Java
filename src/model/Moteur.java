package model;

public class Moteur {
    private int nbChevaux;
    private String marque;
    private String modele;
    private Carburant carburant;

    public Moteur(String modele, String marque, int nbChevaux, Carburant carburant) {
        if (nbChevaux <= 0) throw new IllegalArgumentException("La puissance du moteur doit être positive");
        this.modele = modele;
        this.marque = marque;
        this.nbChevaux = nbChevaux;
        this.carburant = carburant;
    }

    public Moteur(String modele, String marque, int nbChevaux) {
        this(modele, marque, nbChevaux, Carburant.ESSENCE);
    }

    @Override
    public String toString() {
        return modele + " (" + marque + ", " + nbChevaux + " ch, " + carburant + ")";
    }

    public int getNbChevaux() {
        return nbChevaux;
    }

    public void setNbChevaux(int nbChevaux) {
        this.nbChevaux = nbChevaux;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public Carburant getCarburant() {
        return carburant;
    }

    public void setCarburant(Carburant carburant) {
        this.carburant = carburant;
    }
}
