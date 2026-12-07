package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Paiement;
import tn.esprit.asi.autoloc.repositories.PaiementRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaiementServiceImpl implements IPaiementService{
    private final PaiementRepository paiementRepository;

    @Override
    public Paiement ajouterpaiement(Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @Override
    public void supprimerpaiement(Long idpaiement) {
        paiementRepository.deleteById(idpaiement);

    }

    @Override
    public Paiement modifierpaiement(Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @Override
    public List<Paiement> afficherListe() {
        return paiementRepository.findAll();
    }

    @Override
    public Paiement paiementParId(Long idpaiement) {
        return paiementRepository.findById(idpaiement).orElse(null);
    }

    @Override
    public List<Paiement> ajouterListe(List<Paiement> paiements) {
        return paiementRepository.saveAll(paiements);
    }
}
