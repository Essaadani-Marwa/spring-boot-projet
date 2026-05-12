package com.example.demo.DTO;

//import de lombok(Data, AllArgsConstructor et NoArgsConstructor)
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data // genere setters et getters
@AllArgsConstructor // genere constructeur parametre
@NoArgsConstructor // genere constructeur non paramtre
public class EtudiantResponseDTO {
    private String nom;
    private String email;
    private String telephone;
    private Integer age;
    private String filiereNom;
    private String filiereCode;
}
