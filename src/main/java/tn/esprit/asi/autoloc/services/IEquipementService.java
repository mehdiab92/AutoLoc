package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Equipement;

import java.util.List;

public interface IEquipementService {
    Equipement ajouterequipement(Equipement equipement);
    void supprimerequipement(Long idequipement);
    Equipement modifierequipement(Equipement equipement);
    List<Equipement> afficherListe();
    Equipement equipementParId(Long idequipement);
    List<Equipement> ajouterListe(List<Equipement> equipements);

}
