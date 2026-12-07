package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Vehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule ajoutervehicule(Vehicule vehicule);
    void supprimervehicule(Long idvehicule);
    Vehicule modifiervehicule(Vehicule vehicule);
    List<Vehicule> afficherListe();
    Vehicule vehiculeParId(Long idvehicule);
    List<Vehicule> ajouterListe(List<Vehicule> vehicules);

}
