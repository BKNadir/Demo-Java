package controller;

import model.Carburant;
import model.TypeVehicule;

import java.util.EnumMap;
import java.util.Map;

/**
 * Les valeurs brutes saisies dans le formulaire, transmises par la vue au contrôleur.
 * Le contrôleur se charge de les vérifier et de les convertir.
 */
public class SaisieVehicule {
    public TypeVehicule type;
    public String marque = "";
    public String modele = "";
    public String annee = "";
    public String couleur = "";
    public String prix = "";
    public String poids = "";
    public String nbRoue = "";
    public String nbPlace = "";
    public String vitesse = "";

    public boolean avecMoteur;
    public String moteurModele = "";
    public String moteurMarque = "";
    public String moteurChevaux = "";
    public Carburant carburant;

    /** Valeur de chaque champ spécifique ("true"/"false" pour les cases à cocher). */
    public final Map<ChampSpecifique, String> specifiques = new EnumMap<>(ChampSpecifique.class);
}
