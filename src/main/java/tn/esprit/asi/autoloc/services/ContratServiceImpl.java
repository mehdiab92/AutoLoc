package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Contrat;
import tn.esprit.asi.autoloc.repositories.AgenceRepository;
import tn.esprit.asi.autoloc.repositories.ContratRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratService{
    private final ContratRepository contratRepository;

    @Override
    public Contrat ajoutercontrat(Contrat contrat) {
        return contratRepository.save(contrat);
    }

    @Override
    public void supprimercontrat(Long idcontrat) {
        contratRepository.deleteById(idcontrat);

    }

    @Override
    public Contrat modifiercontrat(Contrat contrat) {
        return contratRepository.save(contrat);
    }

    @Override
    public List<Contrat> afficherListe() {
        return contratRepository.findAll();
    }

    @Override
    public Contrat contratParId(Long idcontrat) {
        return contratRepository.findById(idcontrat).orElse(null);
    }

    @Override
    public List<Contrat> ajouterListe(List<Contrat> contrats) {
        return contratRepository.saveAll(contrats);
    }
}

