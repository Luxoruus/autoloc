package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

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

// just this cron is for mon 22 buuut i neeeded to change it to the time u can test it fih bambino okkk got it
    @Override
    @Scheduled(cron = "0 0 20 * * SAT")
    public void genererRapportVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        System.out.println("========== RAPPORT VEHICULES ==========");

        System.out.println("Nombre total de véhicules : "
                + vehicules.size());

        System.out.println("Date de génération : " + LocalDateTime.now());

        System.out.println("=======================================");


    }


}




