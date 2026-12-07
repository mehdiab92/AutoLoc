package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Maintenance;
import tn.esprit.asi.autoloc.repositories.EquipementRepository;
import tn.esprit.asi.autoloc.repositories.MaintenanceRpository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements IMaintenanceService{
   private final MaintenanceRpository maintenanceRpository;

    @Override
    public Maintenance ajoutermaintenance(Maintenance maintenance) {
        return maintenanceRpository.save(maintenance);
    }

    @Override
    public void supprimermaintenance(Long idmaintenance) {
        maintenanceRpository.deleteById(idmaintenance);

    }

    @Override
    public Maintenance modifiermaintenance(Maintenance maintenance) {
        return maintenanceRpository.save(maintenance);
    }

    @Override
    public List<Maintenance> afficherListe() {
        return maintenanceRpository.findAll();
    }

    @Override
    public Maintenance maintenanceParId(Long idmaintenance) {
        return maintenanceRpository.findById(idmaintenance).orElse(null);
    }

    @Override
    public List<Maintenance> ajouterListe(List<Maintenance> maintenances) {
        return maintenanceRpository.saveAll(maintenances);
    }
}
