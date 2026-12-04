package view;

import controller.ChampSpecifique;
import controller.SaisieVehicule;
import controller.VehiculeController;
import model.Carburant;
import model.TypeVehicule;

import javax.swing.*;
import java.awt.*;
import java.time.Year;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;

/** Formulaire d'ajout d'un véhicule. Les champs s'adaptent au type choisi. */
public class FormulaireVehiculeDialog extends JDialog {
    private final VehiculeController controleur;

    private final JComboBox<TypeVehicule> type = new JComboBox<>(TypeVehicule.values());
    private final JTextField marque = new JTextField(18);
    private final JTextField modele = new JTextField(18);
    private final JTextField annee = new JTextField(String.valueOf(Year.now().getValue()), 18);
    private final JTextField couleur = new JTextField(18);
    private final JTextField prix = new JTextField(18);
    private final JTextField poids = new JTextField(18);
    private final JTextField roues = new JTextField(18);
    private final JTextField places = new JTextField(18);
    private final JTextField vitesse = new JTextField(18);
    private final JLabel aideRoues = new JLabel();
    private final JLabel aidePlaces = new JLabel();

    private final JCheckBox avecMoteur = new JCheckBox();
    private final JTextField moteurModele = new JTextField(18);
    private final JTextField moteurMarque = new JTextField(18);
    private final JTextField moteurChevaux = new JTextField(18);
    private final JComboBox<Carburant> carburant = new JComboBox<>(Carburant.values());

    private final CardLayout cartes = new CardLayout();
    private final JPanel panneauSpecifique = new JPanel(cartes);
    private final Map<TypeVehicule, Map<ChampSpecifique, JComponent>> champsSpecifiques =
            new EnumMap<>(TypeVehicule.class);

    public FormulaireVehiculeDialog(Frame parent, VehiculeController controleur) {
        super(parent, "Ajouter un véhicule", true);
        this.controleur = controleur;

        // --- Caractéristiques générales ---
        JPanel general = section("Caractéristiques générales");
        ligne(general, "Type", type);
        ligne(general, "Marque", marque);
        ligne(general, "Modèle", modele);
        ligne(general, "Année", annee);
        ligne(general, "Couleur", couleur);
        ligne(general, "Prix (EUR)", prix);
        ligne(general, "Poids (kg)", poids);
        ligne(general, "Nombre de roues", avecAide(roues, aideRoues));
        ligne(general, "Nombre de places", avecAide(places, aidePlaces));
        ligne(general, "Vitesse max (km/h)", vitesse);

        // --- Moteur ---
        JPanel moteur = section("Moteur");
        ligne(moteur, "", avecMoteur);
        ligne(moteur, "Modèle du moteur", moteurModele);
        ligne(moteur, "Marque du moteur", moteurMarque);
        ligne(moteur, "Puissance (ch)", moteurChevaux);
        ligne(moteur, "Carburant", carburant);

        // --- Caractéristiques spécifiques : un panneau par type, affiché selon le type choisi ---
        for (TypeVehicule t : TypeVehicule.values()) {
            JPanel panneau = section("Caractéristiques : " + t);
            Map<ChampSpecifique, JComponent> champs = new LinkedHashMap<>();
            for (ChampSpecifique champ : ChampSpecifique.pour(t)) {
                JComponent composant = champ.isBooleen() ? new JCheckBox() : new JTextField(18);
                champs.put(champ, composant);
                ligne(panneau, champ.getLibelle(), composant);
            }
            remplirBas(panneau);
            champsSpecifiques.put(t, champs);
            panneauSpecifique.add(panneau, t.name());
        }

        // --- Boutons ---
        JButton enregistrer = new JButton("Enregistrer");
        JButton annuler = new JButton("Annuler");
        JPanel boutons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        boutons.add(annuler);
        boutons.add(enregistrer);
        getRootPane().setDefaultButton(enregistrer);

        JPanel droite = new JPanel(new BorderLayout());
        droite.add(moteur, BorderLayout.NORTH);
        droite.add(panneauSpecifique, BorderLayout.CENTER);

        JPanel contenu = new JPanel(new GridLayout(1, 2, 10, 0));
        contenu.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        contenu.add(general);
        contenu.add(droite);
        add(contenu, BorderLayout.CENTER);
        add(boutons, BorderLayout.SOUTH);

        // --- Événements ---
        type.addActionListener(e -> majSelonType());
        avecMoteur.addActionListener(e -> majMoteur());
        enregistrer.addActionListener(e -> enregistrer());
        annuler.addActionListener(e -> dispose());

        majSelonType();
        pack();
        setLocationRelativeTo(parent);
    }

    private TypeVehicule typeChoisi() {
        return (TypeVehicule) type.getSelectedItem();
    }

    /** Active/désactive les champs selon les règles du type choisi. */
    private void majSelonType() {
        TypeVehicule t = typeChoisi();
        majBornes(roues, aideRoues, t.getRouesMin(), t.getRouesMax());
        majBornes(places, aidePlaces, t.getPlacesMin(), t.getPlacesMax());

        boolean electrique = VehiculeController.isElectriqueUniquement(t);
        avecMoteur.setText(electrique ? "Électrique" : "Le véhicule a un moteur");
        if (t.isMoteurObligatoire()) avecMoteur.setSelected(true);
        avecMoteur.setEnabled(!t.isMoteurObligatoire());
        if (electrique) carburant.setSelectedItem(Carburant.ELECTRIQUE);
        majMoteur();

        cartes.show(panneauSpecifique, t.name());
    }

    private void majMoteur() {
        boolean actif = avecMoteur.isSelected();
        moteurModele.setEnabled(actif);
        moteurMarque.setEnabled(actif);
        moteurChevaux.setEnabled(actif);
        carburant.setEnabled(actif && !VehiculeController.isElectriqueUniquement(typeChoisi()));
    }

    private static void majBornes(JTextField champ, JLabel aide, int min, int max) {
        if (min == max) {
            champ.setText(String.valueOf(min));
            champ.setEnabled(false);
            aide.setText("(fixé)");
        } else {
            champ.setEnabled(true);
            aide.setText("(" + min + " à " + max + ")");
        }
    }

    /** Envoie la saisie au contrôleur ; en cas d'erreur, le message est affiché et le formulaire reste ouvert. */
    private void enregistrer() {
        SaisieVehicule s = new SaisieVehicule();
        s.type = typeChoisi();
        s.marque = marque.getText();
        s.modele = modele.getText();
        s.annee = annee.getText();
        s.couleur = couleur.getText();
        s.prix = prix.getText();
        s.poids = poids.getText();
        s.nbRoue = roues.getText();
        s.nbPlace = places.getText();
        s.vitesse = vitesse.getText();
        s.avecMoteur = avecMoteur.isSelected();
        s.moteurModele = moteurModele.getText();
        s.moteurMarque = moteurMarque.getText();
        s.moteurChevaux = moteurChevaux.getText();
        s.carburant = (Carburant) carburant.getSelectedItem();
        champsSpecifiques.get(s.type).forEach((champ, composant) -> s.specifiques.put(champ,
                composant instanceof JCheckBox caseACocher
                        ? String.valueOf(caseACocher.isSelected())
                        : ((JTextField) composant).getText()));

        try {
            controleur.ajouter(s);
            dispose();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Saisie invalide", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ---- Petites aides de mise en page ----

    private static JPanel section(String titre) {
        JPanel panneau = new JPanel(new GridBagLayout());
        panneau.setBorder(BorderFactory.createTitledBorder(titre));
        return panneau;
    }

    private static void ligne(JPanel panneau, String libelle, JComponent composant) {
        int y = panneau.getComponentCount() / 2;
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = y;
        c.insets = new Insets(3, 6, 3, 6);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0;
        panneau.add(new JLabel(libelle), c);
        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        panneau.add(composant, c);
    }

    /** Pousse les champs vers le haut du panneau. */
    private static void remplirBas(JPanel panneau) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = panneau.getComponentCount();
        c.weighty = 1;
        panneau.add(Box.createGlue(), c);
    }

    private static JPanel avecAide(JTextField champ, JLabel aide) {
        JPanel p = new JPanel(new BorderLayout(6, 0));
        p.add(champ, BorderLayout.CENTER);
        p.add(aide, BorderLayout.EAST);
        return p;
    }
}
