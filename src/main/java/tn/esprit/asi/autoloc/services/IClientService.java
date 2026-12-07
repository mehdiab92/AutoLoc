package tn.esprit.asi.autoloc.services;

import tn.esprit.asi.autoloc.entities.Client;
import tn.esprit.asi.autoloc.entities.Client;

import java.util.List;

public interface IClientService {
    Client ajouterclient(Client client);
    void supprimerclient(Long idclient);
    Client modifierclient(Client client);
    List<Client> afficherListe();
    Client clientParId(Long idclient);
    List<Client> ajouterListe(List<Client> clients);


}
