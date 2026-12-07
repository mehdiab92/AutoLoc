package tn.esprit.asi.autoloc.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.asi.autoloc.entities.Reservation;
import tn.esprit.asi.autoloc.services.IReservationService;

import java.util.List;

@RestController
@RequestMapping("/reservation")
@RequiredArgsConstructor
public class ReservationController {
    private final IReservationService reservationService;
    @PostMapping ("/addR")
        Reservation ajouterR (@RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
        }
        @DeleteMapping("/deleteR/{idReservation}")
        void supprimerR(@PathVariable Long idReservation) {
            reservationService.supprimerReservation(idReservation);
        }
        @PutMapping("/updateR")
        Reservation modifierR(@RequestBody Reservation reservation) {
            return reservationService.modifierReservation(reservation);
        }
        @GetMapping("/afficherRes")
        List<Reservation> afficherListe() {
            return reservationService.afficherListe();
        }
        @GetMapping("/getR/{idReservation}")
        Reservation reservationParId(@PathVariable Long idReservation) {
            return reservationService.reservationParId(idReservation);
        }
        @PostMapping("/addListR")
        List<Reservation> ajouterListe(@RequestBody List<Reservation> reservations) {
            return reservationService.ajouterListe(reservations);
        }

}
