package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.example.demo.DTO.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

@SpringBootTest
class EtudiantServiceIntegrationTest {
    @Autowired
    private EtudiantService etudiantService;
    @Autowired
    private FiliereService filiereService;
    @Test
    void testAjouter(){
        FiliereDTO filiereDTO= new FiliereDTO();
        filiereDTO.setNom("informatique");
        filiereDTO.setCode("info");
        filiereService.ajouter(filiereDTO);
        Long filiereId= filiereService.getTous().get(0).getId();
        
        EtudiantDTO dto= new EtudiantDTO();
        dto.setNom("marwa");
        dto.setEmail("marwa@gmail.com");
        dto.setTelephone("0619342596");
        dto.setAge(19);
        dto.setFiliereId(filiereId);

        EtudiantResponseDTO r=etudiantService.ajouterEtudiant(dto);
        assertEquals("marwa", r.getNom());
        assertEquals("INFORMATIQUE", r.getFiliereNom());
        }

}
