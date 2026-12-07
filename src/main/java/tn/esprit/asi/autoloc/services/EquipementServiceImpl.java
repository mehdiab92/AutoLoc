package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Equipement;
import tn.esprit.asi.autoloc.repositories.EquipementRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementServiceImpl implements IEquipementService{
    private final EquipementRepository equipementRepository;

    @Override
    public Equipement ajouterequipement(Equipement equipement) {
        return equipementRepository.save(equipement);
    }

    @Override
    public void supprimerequipement(Long idequipement) {
        equipementRepository.deleteById(idequipement);

    }

    @Override
    public Equipement modifierequipement(Equipement equipement) {
        return equipementRepository.save(equipement);
    }

    @Override
    public List<Equipement> afficherListe() {
        return equipementRepository.findAll();
    }

    @Override
    public Equipement equipementParId(Long idequipement) {
        return equipementRepository.findById(idequipement).orElse(null);
    }

    @Override
    public List<Equipement> ajouterListe(List<Equipement> equipements) {
        return equipementRepository.saveAll(equipements);
    }
}
