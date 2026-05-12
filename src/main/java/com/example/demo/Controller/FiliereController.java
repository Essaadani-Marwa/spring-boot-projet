package com.example.demo.Controller;
//import de echange des donnees
import com.example.demo.Service.FiliereServiceImplementation;
import com.example.demo.DTO.*;
//import de validation
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
//import de spring framework
import org.springframework.web.bind.annotation.*;
//import pour liste
import java.util.List;
import io.swagger.v3.oas.annotations.*;
@RestController // class controuleur rest retourn de JSON
@RequestMapping("/filieres") // chemin base de tous les endponits(filieres)
public class FiliereController {
    @Autowired // injection de dependance automatique
    private FiliereServiceImplementation service;

    @GetMapping // pour recuperer des donnees
    @Operation (summary= "recuperer toutes les filieres", description="retourne la liste complete de toutes les filieres")
    public List<FiliereResponseDTO> LireTous() {
        return service.getTous();
    }

    @PutMapping("/{id}") // modifier des donnees
    @Operation (summary="modifier la filiere", description="modifier une filiere existante")
    public FiliereResponseDTO modifier(@PathVariable Long id, @RequestBody FiliereDTO dto) {
        return service.modifier(id, dto);
    }

    @PostMapping // creer des donnees
    @Operation (summary="ajouter une filiere", description="ajouter une nouvelle filiere")
    public FiliereResponseDTO ajouter(@Valid @RequestBody FiliereDTO dto) {
        return service.ajouter(dto);
    }

    @DeleteMapping("/{id}") // supprimer les donnees
    @Operation (summary="supprimer la filiere", description="supprimer une filiere existante")
    public void DeleteFiliere(@PathVariable Long id) {
        service.DeleteFiliere(id);
    }
}
