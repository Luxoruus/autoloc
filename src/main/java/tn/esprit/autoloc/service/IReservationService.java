package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation ajouterReservation(Reservation reservation);
    Reservation modifierReservation(Reservation reservation);
    List<Reservation> afficherReservations();
    Reservation afficherReservationById(Long id);
    void supprimerReservationById(Long id);
    List<Reservation> retournerReservationsDateDebutApres(LocalDate date);
    List<Reservation> retournerReservationsDateFinAvant(LocalDate date);
    List<Reservation> retournerReservationsParClient(Long idClient);
    List<Object[]> compterReservationsParClient();
}
