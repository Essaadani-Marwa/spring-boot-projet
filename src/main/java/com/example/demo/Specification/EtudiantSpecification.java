package com.example.demo.Specification;
import com.example.demo.Modele.*;
import org.springframework.data.jpa.domain.Specification;
public class EtudiantSpecification {
    public static Specification<Etudiant> nomCommencePar(String lettre){
        return (root, query, cb) ->cb.like(root.get("nom"), lettre +"%");
    }
    public static Specification<Etudiant> ageEgale(Integer age){
        return (root, query, cb) ->cb.equal(root.get("age"), age);
    }
}
