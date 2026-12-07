package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Employe;
import tn.esprit.asi.autoloc.repositories.ContratRepository;
import tn.esprit.asi.autoloc.repositories.EmployeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService{
    private final EmployeRepository employeRepository;

    @Override
    public Employe ajouteremploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public void supprimeremploye(Long idemploye) {
        employeRepository.deleteById(idemploye);

    }

    @Override
    public Employe modifieremploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public List<Employe> afficherListe() {
        return employeRepository.findAll();
    }

    @Override
    public Employe employeParId(Long idemploye) {
        return employeRepository.findById(idemploye).orElse(null);
    }

    @Override
    public List<Employe> ajouterListe(List<Employe> employes) {
        return employeRepository.saveAll(employes);
    }
}
