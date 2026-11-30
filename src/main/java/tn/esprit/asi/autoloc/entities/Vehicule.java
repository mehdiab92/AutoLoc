package tn.esprit.asi.autoloc.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.sql.ClientInfoStatus;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "vehicule")
public class Vehicule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVehicule;

    private String immatriculation;
    private String marque;
    private String modele;

    @Enumerated(EnumType.STRING)
    private CategorieVehicule categorie;

    private BigDecimal tarifJournalier;

    @Enumerated(EnumType.STRING)
    private StatutVehicule statut;

    @ManyToOne
    private Agence agence;

    @OneToMany(mappedBy = "vehicule")
    private List<Reservation> reservations;

    @OneToMany(mappedBy = "vehicule")
    private List<Maintenance> maintenances;

    @ManyToMany
    List<Equipement> equipements;


    // Getters et Setters
}