package view;

import model.Comparaison;
import model.Vehicule;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

/** Fenêtre affichant la comparaison de deux véhicules ; la meilleure valeur est surlignée en vert. */
public class ComparaisonDialog extends JDialog {
    private static final Color VERT = new Color(198, 239, 206);
    private static final Color GRIS = new Color(242, 242, 242);

    public ComparaisonDialog(Frame parent, Comparaison comparaison) {
        super(parent, "Comparaison", true);
        Vehicule a = comparaison.getA();
        Vehicule b = comparaison.getB();
        List<Comparaison.Ligne> lignes = comparaison.getLignes();

        JTable table = new JTable(new AbstractTableModel() {
            private final String[] colonnes = {"Critère", a.getNomCourt(), b.getNomCourt()};

            @Override public int getRowCount() { return lignes.size(); }
            @Override public int getColumnCount() { return 3; }
            @Override public String getColumnName(int c) { return colonnes[c]; }

            @Override
            public Object getValueAt(int ligne, int colonne) {
                Comparaison.Ligne l = lignes.get(ligne);
                return switch (colonne) {
                    case 0 -> l.libelle();
                    case 1 -> l.valeurA();
                    default -> l.valeurB();
                };
            }
        });
        table.setRowHeight(24);
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object valeur, boolean selectionne,
                                                           boolean focus, int ligne, int colonne) {
                super.getTableCellRendererComponent(t, valeur, false, false, ligne, colonne);
                Comparaison.Ligne l = lignes.get(ligne);
                boolean gagnant = (colonne == 1 && l.gagnant() > 0) || (colonne == 2 && l.gagnant() < 0);
                setBackground(gagnant ? VERT : l.chiffree() ? Color.WHITE : GRIS);
                setFont(getFont().deriveFont(gagnant || colonne == 0 ? Font.BOLD : Font.PLAIN));
                return this;
            }
        });

        Vehicule vainqueur = comparaison.getVainqueur();
        JLabel resultat = new JLabel("<html>Score : <b>" + comparaison.getScoreA() + " - " + comparaison.getScoreB()
                + "</b> &nbsp;&nbsp; " + (vainqueur == null ? "Égalité !" : "Avantage : <b>" + vainqueur.getNomCourt() + "</b>")
                + "</html>");
        resultat.setFont(resultat.getFont().deriveFont(15f));
        resultat.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton fermer = new JButton("Fermer");
        fermer.addActionListener(e -> dispose());
        JPanel bas = new JPanel(new BorderLayout());
        bas.add(resultat, BorderLayout.CENTER);
        bas.add(fermer, BorderLayout.EAST);
        bas.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bas, BorderLayout.SOUTH);
        setSize(720, 480);
        setLocationRelativeTo(parent);
    }
}
