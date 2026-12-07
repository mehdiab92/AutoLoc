package tn.esprit.asi.autoloc.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Contrat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idContrat;
    LocalDate dateSignature;
    BigDecimal montantTotal;
    boolean valide;
    @OneToOne (mappedBy = "contrat")
    Reservation reservation;
    @OneToMany (mappedBy = "contrat")
    List<Paiement> paiements;

}
