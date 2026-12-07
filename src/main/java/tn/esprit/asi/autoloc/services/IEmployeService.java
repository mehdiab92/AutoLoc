package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Employe;

import java.util.List;

public interface IEmployeService {
    Employe ajouteremploye(Employe employe);
    void supprimeremploye(Long idemploye);
    Employe modifieremploye(Employe employe);
    List<Employe> afficherListe();
    Employe employeParId(Long idemploye);
    List<Employe> ajouterListe(List<Employe> employes);

}
