package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/** Contient tous les véhicules enregistrés et leur attribue un numéro unique. */
public class Garage {
    private final List<Vehicule> vehicules = new ArrayList<>();
    private int prochainId = 1;

    public Vehicule ajouter(Vehicule vehicule) {
        vehicule.setId(prochainId++);
        vehicules.add(vehicule);
        return vehicule;
    }

    public boolean supprimer(int id) {
        return vehicules.removeIf(v -> v.getId() == id);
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
