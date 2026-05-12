package com.example.demo.Service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.*;

import com.example.demo.DTO.EtudiantResponseDTO;
import com.example.demo.Modele.Etudiant;
import com.example.demo.Repository.EtudiantRepository;

@ExtendWith(MockitoExtension.class)

class EtudiantServiceTest {
    @Mock
    private EtudiantRepository etudiantRepository;
    @InjectMocks
    private EtudiantServiceImplementation etudiantService;

    @Test
    void testGetTousLesEtudiants() {
        Etudiant e1 = new Etudiant();
        e1.setId(1L);
        e1.setNom("marwa");
        e1.setEmail("marwa@gmail.com");
        e1.setTelephone("0612468823");
        e1.setAge(20);

        Etudiant e2 = new Etudiant();
        e2.setId(2L);
        e2.setNom("imane");
        e2.setEmail("imane@gmail.com");
        e2.setTelephone("0627394013");
        e2.setAge(25);

        List<Etudiant> etudiants = Arrays.asList(e1, e2);

        when(etudiantRepository.findAll())
                .thenReturn(etudiants);
        List<EtudiantResponseDTO> resultats = etudiantService.getTousLesEtudiants();
        assertEquals(2, resultats.size());
        assertEquals("marwa", resultats.get(0).getNom());
        assertEquals("imane", resultats.get(1).getNom());
        verify(etudiantRepository, times(1)).findAll();
    }
}
