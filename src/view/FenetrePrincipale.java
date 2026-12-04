package view;

import controller.VehiculeController;
import model.Critere;
import model.TypeVehicule;
import model.Vehicule;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

/** Fenêtre principale : liste des véhicules, filtres et actions. */
public class FenetrePrincipale extends JFrame {
    private static final String TOUS_LES_TYPES = "Tous les types";
    private static final String ORDRE_AJOUT = "Ordre d'ajout";

    private final VehiculeController controleur;
    private final VehiculeTableModel tableModel = new VehiculeTableModel();
    private final JTable table = new JTable(tableModel);
    private final JComboBox<Object> filtreType = new JComboBox<>();
    private final JComboBox<Object> tri = new JComboBox<>();
    private final JButton boutonDetails = new JButton("Détails");
    private final JButton boutonComparer = new JButton("Comparer");
    private final JButton boutonSupprimer = new JButton("Supprimer");
    private final JLabel statut = new JLabel();

    public FenetrePrincipale(VehiculeController controleur) {
        super("Gestionnaire de véhicules");
        this.controleur = controleur;
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // --- Barre du haut : actions, filtre et tri ---
        JButton boutonAjouter = new JButton("Ajouter un véhicule");
        filtreType.addItem(TOUS_LES_TYPES);
        for (TypeVehicule type : TypeVehicule.values()) filtreType.addItem(type);
        tri.addItem(ORDRE_AJOUT);
        for (Critere critere : Critere.values()) tri.addItem(critere);

        JPanel barre = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        barre.add(boutonAjouter);
        barre.add(boutonDetails);
        barre.add(boutonComparer);
        barre.add(boutonSupprimer);
        barre.add(Box.createHorizontalStrut(20));
        barre.add(new JLabel("Type :"));
        barre.add(filtreType);
        barre.add(new JLabel("Classer par :"));
        barre.add(tri);

        // --- Tableau ---
        table.setAutoCreateRowSorter(true); // clic sur un en-tête = tri par colonne
        table.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        table.setRowHeight(24);
        table.getColumnModel().getColumn(0).setMaxWidth(50);

        statut.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));

        add(barre, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(statut, BorderLayout.SOUTH);

        // --- Événements ---
        boutonAjouter.addActionListener(e -> new FormulaireVehiculeDialog(this, controleur).setVisible(true));
        boutonDetails.addActionListener(e -> afficherDetails());
        boutonComparer.addActionListener(e -> comparer());
        boutonSupprimer.addActionListener(e -> supprimer());
        filtreType.addActionListener(e -> rafraichir());
        tri.addActionListener(e -> rafraichir());
        table.getSelectionModel().addListSelectionListener(e -> majBoutons());
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && table.getSelectedRow() >= 0) afficherDetails();
            }
        });

        rafraichir();
        setSize(1050, 520);
        setLocationRelativeTo(null);
    }

    /** Recharge le tableau depuis le contrôleur (appelé à chaque modification du modèle). */
    public void rafraichir() {
        TypeVehicule type = filtreType.getSelectedItem() instanceof TypeVehicule t ? t : null;
        Critere critere = tri.getSelectedItem() instanceof Critere c ? c : null;
        table.getRowSorter().setSortKeys(null); // le classement choisi remplace le tri par colonne
        tableModel.setVehicules(controleur.getVehicules(type, critere));
        statut.setText(tableModel.getRowCount() + " véhicule(s) affiché(s) sur " + controleur.getNombreTotal()
                + "   -   Astuce : Ctrl+clic pour sélectionner 2 véhicules à comparer, double-clic pour les détails");
        majBoutons();
    }

    private void majBoutons() {
        int nb = table.getSelectedRowCount();
        boutonDetails.setEnabled(nb == 1);
        boutonComparer.setEnabled(nb == 2);
        boutonSupprimer.setEnabled(nb >= 1);
    }

    private List<Vehicule> selection() {
        List<Vehicule> liste = new ArrayList<>();
        for (int ligne : table.getSelectedRows()) {
            liste.add(tableModel.getVehicule(table.convertRowIndexToModel(ligne)));
        }
        return liste;
    }

    private void afficherDetails() {
        Vehicule v = selection().get(0);
        DefaultTableModel modele = new DefaultTableModel(new Object[]{"Propriété", "Valeur"}, 0) {
            @Override
            public boolean isCellEditable(int ligne, int colonne) {
                return false;
            }
        };
        v.getProprietes().forEach((cle, valeur) -> modele.addRow(new Object[]{cle, valeur}));
        JTable details = new JTable(modele);
        details.setRowHeight(22);
        JScrollPane defilement = new JScrollPane(details);
        defilement.setPreferredSize(new Dimension(500, 380));
        JOptionPane.showMessageDialog(this, defilement, v.getNomCourt(), JOptionPane.PLAIN_MESSAGE);
    }

    private void comparer() {
        List<Vehicule> choisis = selection();
        new ComparaisonDialog(this, controleur.comparer(choisis.get(0), choisis.get(1))).setVisible(true);
    }

    private void supprimer() {
        List<Vehicule> choisis = selection();
        String message = choisis.size() == 1
                ? "Supprimer " + choisis.get(0).getNomCourt() + " ?"
                : "Supprimer les " + choisis.size() + " véhicules sélectionnés ?";
        int reponse = JOptionPane.showConfirmDialog(this, message, "Confirmation", JOptionPane.YES_NO_OPTION);
        if (reponse == JOptionPane.YES_OPTION) {
            choisis.forEach(controleur::supprimer);
        }
    }
}
