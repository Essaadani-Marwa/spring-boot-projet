package com.example.demo.Service;
import java.util.List;
import com.example.demo.DTO.EtudiantDTO;
import com.example.demo.DTO.EtudiantResponseDTO;

public interface EtudiantService {
    EtudiantResponseDTO ajouterEtudiant(EtudiantDTO dto);
    List<EtudiantResponseDTO> getTousLesEtudiants();
    EtudiantResponseDTO getEtudiantById(Long id);
    EtudiantResponseDTO modifier(Long id, EtudiantDTO dto);
    List<EtudiantResponseDTO> getEtudiants(int age);
    void supprimerEtudiant(Long id);
    List<EtudiantResponseDTO>getEtudiantByNomEtAge(String lettre, Integer age);
}
