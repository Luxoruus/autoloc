package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class VehiculeService implements IVehiculeService {
    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;

    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> afficherVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule afficherVehiculeById(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public void supprimerVehiculeById(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Equipement equipement = equipementRepository.findById(idEquipement).get();

        vehicule.getEquipements().add(equipement);

        vehiculeRepository.save(vehicule);
        return vehicule;
    }

    @Override
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Equipement equipement = equipementRepository.findById(idEquipement).get();

        vehicule.getEquipements().remove(equipement);

        vehiculeRepository.save(vehicule);
        return vehicule;
    }

    @Override
    @Scheduled(fixedRate = 60000, initialDelay = 5000)
    public void actualiserEtatVehicule() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        System.out.println("===== ACTUALISATION DES VEHICULES =====");
        System.out.println("somme vehicule : " + vehicules.size());
        System.out.println("DATE D'actualisation" + LocalDateTime.now());
        System.out.println("=======================================");

    }

    @Override
    @Scheduled(cron = "0 58 21 * * SAT")
    public void genererRapportVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        System.out.println("========== RAPPORT VEHICULES ==========");

        System.out.println("Nombre total de véhicules : "
                + vehicules.size());

        System.out.println("Date de génération : " + LocalDateTime.now());

        System.out.println("=======================================");


    }


    @Override
    public List<Vehicule> retournerVehiculesParMarque(String m) {
        return vehiculeRepository.findByMarque(m);
    }

    @Override
    public List<Vehicule> retournerVehiculesParCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> retournerVehiculesDisponibles() {
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> retournerVehiculesParMarqueContenant(String marque) {
        return vehiculeRepository.findByMarqueContaining(marque);
    }

    @Override
    public List<Vehicule> retournerVehiculesParModeleCommencantPar(String prefix) {
        return vehiculeRepository.findByModeleStartingWith(prefix);
    }

    @Override
    public List<Vehicule> retournerVehiculesTarifSuperieur100() {
        return vehiculeRepository.findByTarifJournalierGreaterThan(BigDecimal.valueOf(100));
    }

    @Override
    public List<Vehicule> retournerVehiculesTarifInferieur50() {
        return vehiculeRepository.findByTarifJournalierLessThan(BigDecimal.valueOf(50));
    }

    @Override
    public List<Vehicule> retournerVehiculesTarifSuperieurOuEgal80() {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(BigDecimal.valueOf(80));
    }

    @Override
    public List<Vehicule> retournerVehiculesParMarqueDisponibles(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> retournerVehiculesSuvOuBerline() {
        return vehiculeRepository.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    @Override
    public List<Vehicule> retournerVehiculesParMarqueTarifInf100(String marque) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, BigDecimal.valueOf(100));
    }

    @Override
    public List<Vehicule> retournerVehiculesDisponiblesTriesParTarifAsc() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> retournerVehiculesTriesParTarifDesc() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }

    @Override
    public List<Vehicule> retournerVehiculesParAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }

    @Override
    public List<Object[]> compterVehiculesParAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }

}




