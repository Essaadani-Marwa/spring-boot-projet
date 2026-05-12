package com.example.demo.Service;

import java.util.*;
import java.util.stream.*;
//import pour les echanges des donnees
import com.example.demo.DTO.*;
import com.example.demo.Modele.*;
import com.example.demo.Repository.*;
//import de spring framework
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import com.example.demo.Specification.*;
@Service
public class EtudiantServiceImplementation implements EtudiantService {

    @Autowired
    private EtudiantRepository repo;
    @Autowired
    private FiliereRepository filiereRepo;

    private EtudiantResponseDTO toDTO(Etudiant e) { // Convertit une entite Etudiant en DTO de reponse
        EtudiantResponseDTO dto = new EtudiantResponseDTO(); // Creer un nouvel objet DTO vide
        dto.setNom(e.getNom()); // Copier les proprietes simples de l'entite vers le DTO
        dto.setEmail(e.getEmail());
        dto.setTelephone(e.getTelephone());
        dto.setAge(e.getAge());
        if (e.getFiliere() != null) {
            dto.setFiliereNom(e.getFiliere().getNom());
            dto.setFiliereCode(e.getFiliere().getCode());
        }
        return dto; // retourne le dto au client
    }

    private Etudiant toEntity(EtudiantDTO dto) { // Convertit un DTO de requete en entite Etudiant
        Etudiant e = new Etudiant(); // Creer une nouvelle entite Etudiant vide
        e.setNom(dto.getNom());
        e.setEmail(dto.getEmail());
        e.setTelephone(dto.getTelephone());
        e.setAge(dto.getAge());
        if (dto.getFiliereId() != null) {
            Filiere f = filiereRepo.findById(dto.getFiliereId())
                    .orElseThrow(() -> new RuntimeException("filiere introuvable"));
            e.setFiliere(f);
        }
        return e; // retourne l'entite a sauvegarder
    }

    @Override
    public EtudiantResponseDTO ajouterEtudiant(EtudiantDTO dto) { // ajouter un etudiant
        System.err.println("in service ajouter");
        return toDTO(repo.save(toEntity(dto)));
    }

    @Override
    public List<EtudiantResponseDTO> getTousLesEtudiants() { // recuperer les etudiants
        return repo.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EtudiantResponseDTO getEtudiantById(Long id) { // recuperer un etudiant par son ID
        Etudiant e = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("etudiant introuvable"));
        return toDTO(e);
    }

    @Override
    public EtudiantResponseDTO modifier(Long id, EtudiantDTO dto) { // modifier un etudiant existant
        System.err.println("in service update");
        Etudiant existingEtudiant = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("etudiant non trouve"));
        existingEtudiant.setNom(dto.getNom());
        existingEtudiant.setEmail(dto.getEmail());
        existingEtudiant.setAge(dto.getAge());
        if (dto.getFiliereId() != null) {
            Filiere f = filiereRepo.findById(dto.getFiliereId())
                    .orElseThrow(() -> new RuntimeException("filiere introuvable"));
            existingEtudiant.setFiliere(f);
        }
        return toDTO(repo.save(existingEtudiant));
    }

    @Override
    public List<EtudiantResponseDTO> getEtudiants(int age) { // recuperer un etudiant filtrer par age
        System.err.println("in service");
        return repo.findByAgeGreaterThan(age)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void supprimerEtudiant(Long id) { // supprimer un etudiant
        repo.deleteById(id);
    }

    public List<EtudiantResponseDTO> getEtudiantByNomEtAge(String lettre, Integer age) {
        Specification<Etudiant> spec= 
        EtudiantSpecification.nomCommencePar(lettre)
        .and(EtudiantSpecification.ageEgale(age));
        return repo.findAll(spec)
        .stream()
        .map(this::toDTO)
        .collect(Collectors.toList());
}
}