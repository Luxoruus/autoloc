package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContratService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/contrat")
@Tag(name = "Contracts Management", description = "APIs to manage the contracts")
public class ContratController {
    private final IContratService contratService;

    @Operation(summary = "Fetch all contracts", description = "Get all available contracts in the database")
    @GetMapping("/getAll")
    public List<Contrat> getAllContrats(){
        return contratService.afficherContrats();
    }

    @Operation(summary = "Fetch contract by ID", description = "Get a contract via a given ID")
    @GetMapping("/get/{idContrat}")
    public Contrat getContrat(@PathVariable Long idContrat){
        System.out.println(idContrat);
        return contratService.afficherContratById(idContrat);
    }

    @Operation(summary = "Add a contract", description = "Insert a new contract into the database")
    @PostMapping("/new")
    public Contrat addContrat(@RequestBody Contrat contrat){
        return contratService.ajouterContrat(contrat);
    }

    @Operation(summary = "Edit a contract", description = "Modify the details of a contract")
    @PutMapping("/edit")
    public Contrat editContrat(@RequestBody Contrat contrat) {
        return contratService.modifierContrat(contrat);
    }

    @Operation(summary = "Delete a contract by ID", description = "Drop the contract of a given ID")
    @DeleteMapping("/delete/{idContrat}")
    public void deleteContrat(@PathVariable Long idContrat){
        contratService.supprimerContratById(idContrat);
    }
}
