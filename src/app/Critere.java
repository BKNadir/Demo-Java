package app;

import model.Vehicule;

import java.util.function.ToDoubleFunction;

/** Critères numériques utilisés pour comparer et classer les véhicules. */
public enum Critere {
    VITESSE("Vitesse max", "km/h", true, Vehicule::getMaxSpeed),
    PUISSANCE("Puissance", "ch", true, Vehicule::getPuissance),
    PLACES("Places", "", true, Vehicule::getNbPlace),
    PRIX("Prix", "EUR", false, Vehicule::getPrix),
    PRIX_PAR_PLACE("Prix par place", "EUR", false, v -> v.getPrix() / v.getNbPlace()),
    POIDS("Poids (le + léger)", "kg", false, Vehicule::getPoids),
    RAPPORT("Puissance/poids", "ch/t", true, Vehicule::getRapportPuissancePoids),
    ANNEE("Année (le + récent)", "", true, Vehicule::getAnnee);

    private final String libelle;
    private final String unite;
    private final boolean plusGrandEstMieux;
    private final ToDoubleFunction<Vehicule> extracteur;

    Critere(String libelle, String unite, boolean plusGrandEstMieux, ToDoubleFunction<Vehicule> extracteur) {
        this.libelle = libelle;
        this.unite = unite;
        this.plusGrandEstMieux = plusGrandEstMieux;
        this.extracteur = extracteur;
    }

    public double valeur(Vehicule v) {
        return extracteur.applyAsDouble(v);
    }

    /** > 0 si a est meilleur que b, < 0 si b est meilleur, 0 si égalité. */
    public int comparer(Vehicule a, Vehicule b) {
        int cmp = Double.compare(valeur(a), valeur(b));
        return plusGrandEstMieux ? cmp : -cmp;
    }

    public String formater(Vehicule v) {
        double valeur = valeur(v);
        String nombre = valeur == Math.rint(valeur) ? String.format("%.0f", valeur) : String.format("%.1f", valeur);
        return unite.isEmpty() ? nombre : nombre + " " + unite;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
