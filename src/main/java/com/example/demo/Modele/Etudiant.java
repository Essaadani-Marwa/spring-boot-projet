package com.example.demo.Modele;

//import de persistence
import jakarta.persistence.*;
//import de lombok(Data, AllArgsConstructor et NoArgsConstructor)
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data // genere les setters et getters
@AllArgsConstructor // genere constructeur parametre
@NoArgsConstructor // genere constructeur non parametre
@Entity
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) // champs obligatoire validation DB
    private String nom;
    @Column(nullable = false, unique = true) // unicite
    private String email;
    @Column(nullable = false, length = 10)
    private String telephone;
    @Column(nullable = false)
    private Integer age;

    @ManyToOne // relation de filiere avec etudiant, filiere peut avoir plusieurs
               // etudiants,etudiant a une seule filiere
    @JoinColumn(name = "filiere_id")
    private Filiere filiere;

}