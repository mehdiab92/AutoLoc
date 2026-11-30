package tn.esprit.asi.autoloc.entities;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "equipement")
public class Equipement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEquipement;

    private String libelle;

    @ManyToMany(mappedBy = "equipements")
    private Set<Vehicule> vehicules;

    public Equipement() {
    }

    // Getters et Setters
}