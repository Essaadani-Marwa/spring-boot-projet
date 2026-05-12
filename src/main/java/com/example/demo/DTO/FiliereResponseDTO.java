package com.example.demo.DTO;

//import de lombok(Data, AllArgsConstructor et NoArgsConstructor)
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data // genere les setters et getters
@AllArgsConstructor // genere constructeur parametre
@NoArgsConstructor // genere constructeur non parametre
public class FiliereResponseDTO {
    private Long id;
    private String nom;
    private String code;
}
