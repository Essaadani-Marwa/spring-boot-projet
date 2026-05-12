package com.example.demo.Service;
import java.util.List;
import com.example.demo.DTO.FiliereDTO;
import com.example.demo.DTO.FiliereResponseDTO;

public interface FiliereService {
    FiliereResponseDTO ajouter(FiliereDTO dto);
    FiliereResponseDTO modifier(Long id, FiliereDTO dto);
    List<FiliereResponseDTO> getTous();
    void DeleteFiliere(Long id);
}
