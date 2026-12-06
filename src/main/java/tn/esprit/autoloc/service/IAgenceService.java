package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;

import java.util.List;

public interface IAgenceService {
    Agence ajouterAgence(Agence agence);
    Agence modifierAgence(Agence agence);
    List<Agence> afficherAgences();
    Agence afficherAgenceById(Long id);
    void supprimerAgenceById(Long id);
    Agence ajouterAgenceEtAffecterVehicules(Agence agence);
    void suivreNombreAgences();
    List<Agence> retournerAgencesParNomTerminantPar(String suffix);
}
