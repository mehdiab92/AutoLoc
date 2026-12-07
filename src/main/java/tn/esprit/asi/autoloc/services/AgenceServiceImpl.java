package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Agence;
import tn.esprit.asi.autoloc.repositories.AgenceRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService{
    private final AgenceRepository arep ;

    @Override
    public Agence ajouteragence(Agence agence) {
        return arep.save(agence);
    }

    @Override
    public void supprimeragence(Long idagence) {
        arep.deleteById(idagence);

    }

    @Override
    public Agence modifieragence(Agence agence) {
        return arep.save(agence);
    }

    @Override
    public List<Agence> afficherListe() {
        return arep.findAll();
    }

    @Override
    public Agence agenceParId(Long idagence) {
        return arep.findById(idagence).get();
    }

    @Override
    public List<Agence> ajouterListe(List<Agence> agences) {
        return arep.saveAll(agences);
    }
}
