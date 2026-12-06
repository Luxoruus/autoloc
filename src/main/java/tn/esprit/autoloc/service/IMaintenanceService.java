package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface IMaintenanceService {
    Maintenance ajouterMaintenance(Maintenance maintenance);
    Maintenance modifierMaintenance(Maintenance maintenance);
    List<Maintenance> afficherMaintenances();
    Maintenance afficherMaintenanceById(Long id);
    void supprimerMaintenanceById(Long id);
    List<Maintenance> retournerMaintenancesDateFinEntre(LocalDate dateDebut, LocalDate dateFin);
}
