package com.example.demo.Repository;

import java.util.*;
import com.example.demo.Modele.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long>, JpaSpecificationExecutor<Etudiant>
{
    List<Etudiant> findByAgeGreaterThan(int age);
    
}