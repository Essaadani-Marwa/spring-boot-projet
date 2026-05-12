package com.example.demo.DTO;

//import de validation
import jakarta.validation.constraints.NotBlank;
//import de lombok(Data, AllArgsConstructor et NoArgsConstructor)
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data // genere les setters et getters
@AllArgsConstructor // genere constructeur parametre
@NoArgsConstructor // genere constructeur non parametre
public class FiliereDTO {
    @NotBlank
    private String nom;
    @NotBlank
    private String code;
}
