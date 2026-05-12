package com.example.demo.Service;
//import spring frame work
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
//import pour les echanges de donnees
import com.example.demo.Repository.*;
import com.example.demo.DTO.FiliereDTO;
import com.example.demo.DTO.FiliereResponseDTO;
import com.example.demo.Modele.*;
import java.util.*;
import java.util.stream.*;

@Service
public class FiliereServiceImplementation implements FiliereService {

    @Autowired
    private FiliereRepository repo;

    private FiliereResponseDTO toDTO(Filiere f) { //Convertit une entite Etudiant en DTO de reponse
        FiliereResponseDTO dto = new FiliereResponseDTO(); //creer un dto vide
        dto.setNom(f.getNom());
        dto.setCode(f.getCode());
        return dto;
    }

    private Filiere toEntity(FiliereDTO dto) { //Convertit un DTO de requete en entite Etudiant
        Filiere f = new Filiere(); //creer une entite filiere vide
        f.setNom(dto.getNom().toUpperCase());
        f.setCode(dto.getCode());
        return f;
    }
@Override
    public FiliereResponseDTO ajouter(FiliereDTO dto) { //ajouter une filiere
        return toDTO(repo.save(toEntity(dto)));
    }
@Override
    public FiliereResponseDTO modifier(Long id, FiliereDTO dto) { //modifier une filiere deja existe
        Filiere existingFiliere = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Filiere non trouvee"));
        existingFiliere.setCode(dto.getCode());
        existingFiliere.setNom(dto.getNom().toUpperCase());
        return toDTO(repo.save(existingFiliere));
    }
@Override
    public List<FiliereResponseDTO> getTous() { //recuperer tout les filieres
        return repo.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
@Override
    public void DeleteFiliere(Long id) { //supprimer une filiere
        repo.deleteById(id);
    }
}
