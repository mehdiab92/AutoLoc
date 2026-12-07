package tn.esprit.asi.autoloc.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.asi.autoloc.entities.Reservation;
import tn.esprit.asi.autoloc.repositories.ReservationRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService{

    private final ReservationRepository reservationRepository;


    @Override
    public Reservation ajouterReservation(Reservation reservation) {
        Reservation r= reservationRepository.save(reservation);
        if (r.getDateDebut() == null){
            throw new RuntimeException("Date de début de réservation ne peut pas être nulle");
        }
        return reservationRepository.save(reservation);
    }

    @Override
    public void supprimerReservation(Long idReservation) {
        reservationRepository.deleteById(idReservation);

    }

    @Override
    public Reservation modifierReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> afficherListe() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation reservationParId(Long idReservation) {
        return reservationRepository.findById(idReservation).get();
    }

    @Override
    public List<Reservation> ajouterListe(List<Reservation> reservations) {
        return  reservationRepository.saveAll(reservations);
    }
}
