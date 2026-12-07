package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Vehicule;
import tn.esprit.asi.autoloc.repositories.MaintenanceRpository;
import tn.esprit.asi.autoloc.repositories.VehiculeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService{
    private final VehiculeRepository vehiculeRepository;

    @Override
    public Vehicule ajoutervehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void supprimervehicule(Long idvehicule) {
        vehiculeRepository.deleteById(idvehicule);

    }

    @Override
    public Vehicule modifiervehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> afficherListe() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule vehiculeParId(Long idvehicule) {
        return vehiculeRepository.findById(idvehicule).orElse(null);
    }

    @Override
    public List<Vehicule> ajouterListe(List<Vehicule> vehicules) {
        return vehiculeRepository.saveAll(vehicules);
    }
}
