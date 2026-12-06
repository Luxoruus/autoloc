package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    List<Vehicule> afficherVehicules();
    Vehicule afficherVehiculeById(Long id);
    void supprimerVehiculeById(Long id);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    void actualiserEtatVehicule();
    void genererRapportVehicules();
    List<Vehicule> retournerVehiculesParMarque(String m);
    List<Vehicule> retournerVehiculesParCategorie(CategorieVehicule categorie);
    List<Vehicule> retournerVehiculesDisponibles();
    List<Vehicule> retournerVehiculesParMarqueContenant(String marque);
    List<Vehicule> retournerVehiculesParModeleCommencantPar(String prefix);
    List<Vehicule> retournerVehiculesTarifSuperieur100();
    List<Vehicule> retournerVehiculesTarifInferieur50();
    List<Vehicule> retournerVehiculesTarifSuperieurOuEgal80();
    List<Vehicule> retournerVehiculesParMarqueDisponibles(String marque);
    List<Vehicule> retournerVehiculesSuvOuBerline();
    List<Vehicule> retournerVehiculesParMarqueTarifInf100(String marque);
    List<Vehicule> retournerVehiculesDisponiblesTriesParTarifAsc();
    List<Vehicule> retournerVehiculesTriesParTarifDesc();
    List<Vehicule> retournerVehiculesParAgence(Long idAgence);
    List<Object[]> compterVehiculesParAgence();
}
