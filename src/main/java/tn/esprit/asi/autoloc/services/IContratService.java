package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Contrat;

import java.util.List;

public interface IContratService {
    Contrat ajoutercontrat(Contrat contrat);
    void supprimercontrat(Long idcontrat);
    Contrat modifiercontrat(Contrat contrat);
    List<Contrat> afficherListe();
    Contrat contratParId(Long idcontrat);
    List<Contrat> ajouterListe(List<Contrat> contrats);

}
