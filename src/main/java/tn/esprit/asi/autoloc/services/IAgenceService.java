package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Agence;

import java.util.List;

public interface IAgenceService {

    Agence ajouteragence(Agence agence);
    void supprimeragence(Long idagence);
    Agence modifieragence(Agence agence);
    List<Agence> afficherListe();
    Agence agenceParId(Long idagence);
    List<Agence> ajouterListe(List<Agence> agences);



}
