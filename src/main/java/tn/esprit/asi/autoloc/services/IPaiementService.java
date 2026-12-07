package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Paiement;

import java.util.List;

public interface IPaiementService {
    Paiement ajouterpaiement(Paiement paiement);
    void supprimerpaiement(Long idpaiement);
    Paiement modifierpaiement(Paiement paiement);
    List<Paiement> afficherListe();
    Paiement paiementParId(Long idpaiement);
    List<Paiement> ajouterListe(List<Paiement> paiements);

}
