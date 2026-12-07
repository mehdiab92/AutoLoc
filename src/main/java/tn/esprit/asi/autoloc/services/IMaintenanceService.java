package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Maintenance;

import java.util.List;

public interface IMaintenanceService {
    Maintenance ajoutermaintenance(Maintenance maintenance);
    void supprimermaintenance(Long idmaintenance);
    Maintenance modifiermaintenance(Maintenance maintenance);
    List<Maintenance> afficherListe();
    Maintenance maintenanceParId(Long idmaintenance);
    List<Maintenance> ajouterListe(List<Maintenance> maintenances);

}

