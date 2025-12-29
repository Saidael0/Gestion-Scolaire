package com.academic.gestionscolaire.repositories;


import com.academic.gestionscolaire.entities.Eleve;
import com.academic.gestionscolaire.entities.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EleveRepository extends JpaRepository<Eleve, Long> {
    List<Eleve> findByFiliere(Filiere filiere);
    List<Eleve> findByFiliereId(Long filiereId);
}