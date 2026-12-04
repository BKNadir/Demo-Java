package view;

import model.Vehicule;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

/** Adapte la liste des véhicules au tableau Swing (JTable). */
public class VehiculeTableModel extends AbstractTableModel {
    private static final String[] COLONNES = {
            "N°", "Type", "Marque", "Modèle", "Année", "Places", "Vitesse (km/h)", "Puissance (ch)", "Prix (EUR)"
    };
    private static final Class<?>[] TYPES = {
            Integer.class, String.class, String.class, String.class, Integer.class,
            Integer.class, Integer.class, Integer.class, Double.class
    };

    private List<Vehicule> vehicules = new ArrayList<>();

    public void setVehicules(List<Vehicule> vehicules) {
        this.vehicules = new ArrayList<>(vehicules);
        fireTableDataChanged();
    }

    public Vehicule getVehicule(int ligne) {
        return vehicules.get(ligne);
    }

    @Override
    public int getRowCount() {
        return vehicules.size();
    }

    @Override
    public int getColumnCount() {
        return COLONNES.length;
    }

    @Override
    public String getColumnName(int colonne) {
        return COLONNES[colonne];
    }

    @Override
    public Class<?> getColumnClass(int colonne) {
        return TYPES[colonne];
    }

    @Override
    public Object getValueAt(int ligne, int colonne) {
        Vehicule v = vehicules.get(ligne);
        return switch (colonne) {
            case 0 -> v.getId();
            case 1 -> v.getType().toString();
            case 2 -> v.getMarque();
            case 3 -> v.getModele();
            case 4 -> v.getAnnee();
            case 5 -> v.getNbPlace();
            case 6 -> v.getMaxSpeed();
            case 7 -> v.getPuissance();
            case 8 -> v.getPrix();
            default -> null;
        };
    }
}
