package tn.esprit.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @GetMapping("/getAll")
    public List<Vehicule> getAllVehicules(){
        return vehiculeService.afficherVehicules();
    }

    @GetMapping("/get/{idVehicule}")
    public Vehicule getVehicule(@PathVariable Long idVehicule){
        System.out.println(idVehicule);
        return vehiculeService.afficherVehiculeById(idVehicule);
    }

    @PostMapping("/new")
    public Vehicule addVehicule(@RequestBody Vehicule vehicule){
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @PutMapping("/edit")
    public Vehicule editVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @DeleteMapping("/delete/{idVehicule}")
    public void deleteVehicule(@PathVariable Long idVehicule){
        vehiculeService.supprimerVehiculeById(idVehicule);
    }

    @PutMapping("/desaffecter/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/affecter/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @GetMapping("/getByMarque/{marque}")
    public List<Vehicule> getVehiculesByMarque(@PathVariable String marque) {
        return vehiculeService.retournerVehiculesParMarque(marque);
    }

    @GetMapping("/getByCategorie/{categorie}")
    public List<Vehicule> getVehiculesByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.retournerVehiculesParCategorie(categorie);
    }

    @GetMapping("/getDisponibles")
    public List<Vehicule> getVehiculesDisponibles() {
        return vehiculeService.retournerVehiculesDisponibles();
    }

    @GetMapping("/getByMarqueContaining/{marque}")
    public List<Vehicule> getVehiculesByMarqueContaining(@PathVariable String marque) {
        return vehiculeService.retournerVehiculesParMarqueContenant(marque);
    }

    @GetMapping("/getByModeleStartingWith/{prefix}")
    public List<Vehicule> getVehiculesByModeleStartingWith(@PathVariable String prefix) {
        return vehiculeService.retournerVehiculesParModeleCommencantPar(prefix);
    }

    @GetMapping("/getTarifSup100")
    public List<Vehicule> getVehiculesTarifSup100() {
        return vehiculeService.retournerVehiculesTarifSuperieur100();
    }

    @GetMapping("/getTarifInf50")
    public List<Vehicule> getVehiculesTarifInf50() {
        return vehiculeService.retournerVehiculesTarifInferieur50();
    }

    @GetMapping("/getTarifSupEgal80")
    public List<Vehicule> getVehiculesTarifSupEgal80() {
        return vehiculeService.retournerVehiculesTarifSuperieurOuEgal80();
    }

    @GetMapping("/getByMarqueDisponibles/{marque}")
    public List<Vehicule> getVehiculesByMarqueDisponibles(@PathVariable String marque) {
        return vehiculeService.retournerVehiculesParMarqueDisponibles(marque);
    }

    @GetMapping("/getSuvOuBerline")
    public List<Vehicule> getVehiculesSuvOuBerline() {
        return vehiculeService.retournerVehiculesSuvOuBerline();
    }

    @GetMapping("/getByMarqueTarifInf100/{marque}")
    public List<Vehicule> getVehiculesByMarqueTarifInf100(@PathVariable String marque) {
        return vehiculeService.retournerVehiculesParMarqueTarifInf100(marque);
    }

    @GetMapping("/getDisponiblesTarifAsc")
    public List<Vehicule> getVehiculesDisponiblesTarifAsc() {
        return vehiculeService.retournerVehiculesDisponiblesTriesParTarifAsc();
    }

    @GetMapping("/getTarifDesc")
    public List<Vehicule> getVehiculesTarifDesc() {
        return vehiculeService.retournerVehiculesTriesParTarifDesc();
    }

    @GetMapping("/getByAgence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.retournerVehiculesParAgence(idAgence);
    }

    @GetMapping("/countByAgence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.compterVehiculesParAgence();
    }
}
