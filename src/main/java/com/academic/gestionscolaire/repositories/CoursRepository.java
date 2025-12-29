package com.academic.gestionscolaire.repositories;

import com.academic.gestionscolaire.entities.Cours;
import com.academic.gestionscolaire.entities.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {
    List<Cours> findByFiliere(Filiere filiere);
    List<Cours> findByFiliereId(Long filiereId);
    Optional<Cours> findByCode(String code);
}