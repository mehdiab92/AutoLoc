package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Client;
import tn.esprit.asi.autoloc.repositories.ClientRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService{
    private final ClientRepository clientRepository;


    @Override
    public Client ajouterclient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public void supprimerclient(Long idclient) {
        clientRepository.deleteById(idclient);

    }

    @Override
    public Client modifierclient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public List<Client> afficherListe() {
        return clientRepository.findAll();
    }

    @Override
    public Client clientParId(Long idclient) {
        return clientRepository.findById(idclient).orElse(null);
    }

    @Override
    public List<Client> ajouterListe(List<Client> clients) {
        return clientRepository.saveAll(clients);
    }
}
