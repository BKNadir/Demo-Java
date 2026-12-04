package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Contient tous les véhicules enregistrés et leur attribue un numéro unique.
 * Les observateurs (par exemple la vue) sont prévenus à chaque modification.
 */
public class Garage {
    private final List<Vehicule> vehicules = new ArrayList<>();
    private final List<Runnable> observateurs = new ArrayList<>();
    private int prochainId = 1;

    public void ajouterObservateur(Runnable observateur) {
        observateurs.add(observateur);
    }

    private void notifier() {
        observateurs.forEach(Runnable::run);
    }

    public Vehicule ajouter(Vehicule vehicule) {
        vehicule.setId(prochainId++);
        vehicules.add(vehicule);
        notifier();
        return vehicule;
    }

    public boolean supprimer(int id) {
        boolean supprime = vehicules.removeIf(v -> v.getId() == id);
        if (supprime) notifier();
        return supprime;
    }

    public Optional<Vehicule> trouver(int id) {
        return vehicules.stream().filter(v -> v.getId() == id).findFirst();
    }

    public List<Vehicule> parType(TypeVehicule type) {
        return vehicules.stream().filter(v -> v.getType() == type).collect(Collectors.toList());
    }

    public List<Vehicule> getVehicules() {
        return Collections.unmodifiableList(vehicules);
    }

    public int taille() {
        return vehicules.size();
    }
}
