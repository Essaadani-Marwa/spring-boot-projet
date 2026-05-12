package com.example.demo.Controller;

//import pour les echanges de donees
import com.example.demo.DTO.EtudiantDTO;
import com.example.demo.DTO.EtudiantResponseDTO;
import com.example.demo.Service.EtudiantServiceImplementation;
//import spring framework
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
//import pour la validation
import jakarta.validation.Valid;
import java.util.*;
import io.swagger.v3.oas.annotations.*;
@RestController // class controleur rest il retourne donnee JSON
@RequestMapping("/etudiants") // le chemin de base pour tous les endponits
public class EtudiantController {

    @Autowired
    private EtudiantServiceImplementation service;

    @GetMapping // methode http pour lire les donnees
    @Operation (summary="recuperer les etudiants", description="lister les etudiants existants")
    public List<EtudiantResponseDTO> lireTous() {
        return service.getTousLesEtudiants();
    }

    @GetMapping("/{id}") // id est une variable dans URL
    public EtudiantResponseDTO findById(@PathVariable Long id) {
        return service.getEtudiantById(id);
    }

    @PutMapping("/{id}") // methode http pour modifier les donnees
    public EtudiantResponseDTO modifier(@PathVariable Long id, @Valid @RequestBody EtudiantDTO dto) {
        return service.modifier(id, dto);
    }

    @GetMapping("/age/{age}") // filtrage par age
    public List<EtudiantResponseDTO> filtrerParAge(@PathVariable int age) {
        return service.getEtudiants(age);
    }

    @PostMapping // methode http pour creer des donnees
    @Operation (summary="ajouter un etudiant", description="ajouter un nouvel etudiant")
    public EtudiantResponseDTO ajouter(@Valid @RequestBody EtudiantDTO dto) {
        return service.ajouterEtudiant(dto);
    }

    @DeleteMapping("/{id}") // methode http pour supprimer les donnees
    @Operation (summary="supprimer un etudiant", description="supprimer un etudiant existant")
    public void supprimer(@PathVariable Long id) {
        service.supprimerEtudiant(id);
    }
    @GetMapping("/recherche")
    public List<EtudiantResponseDTO> rechercherParNomEtAge(@RequestParam String lettre, @RequestParam Integer age) {
        return service.getEtudiantByNomEtAge(lettre, age);
    }
}