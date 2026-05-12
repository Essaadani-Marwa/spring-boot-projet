package com.example.demo.DTO;

//import de validation(email,NotBlank et NotNull)
import jakarta.validation.constraints.*;
//import de lombok(AllArgsConstructor,Data et NoArgsConstructor)
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data // genere getters et setter
@AllArgsConstructor // genere un constructeur parametre
@NoArgsConstructor // genere un constructeur sans parametres
public class EtudiantDTO {
    @NotBlank(message = "le nom est obligatoire") // validation champ obligatoire avec message personnalise
    private String nom;
    @NotBlank
    @Email // validation format email
    private String email;
    @NotBlank
    private String telephone;
    @NotNull
    private Integer age;
    @NotNull // validation champ obligatoire
    private Long filiereId;

}
