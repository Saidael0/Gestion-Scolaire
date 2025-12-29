package com.academic.gestionscolaire.services;
import com.academic.gestionscolaire.entities.Cours;
import com.academic.gestionscolaire.entities.DossierAdministratif;
import com.academic.gestionscolaire.entities.Eleve;
import com.academic.gestionscolaire.repositories.CoursRepository;
import com.academic.gestionscolaire.repositories.DossierAdministratifRepository;
import com.academic.gestionscolaire.repositories.EleveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Year;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EleveService {

    @Autowired
    private EleveRepository eleveRepository;

    @Autowired
    private DossierAdministratifRepository dossierRepository;

    public List<Eleve> getAllEleves() {
        return eleveRepository.findAll();
    }

    public Optional<Eleve> getEleveById(Long id) {
        return eleveRepository.findById(id);
    }

    public Eleve saveEleve(Eleve eleve) {
        // Création automatique du dossier administratif
        if (eleve.getDossierAdministratif() == null) {
            DossierAdministratif dossier = new DossierAdministratif();
            eleve.setDossierAdministratif(dossier);
            dossier.setEleve(eleve);
        }

        // Sauvegarde de l'élève (cascade sur le dossier)
        Eleve savedEleve = eleveRepository.save(eleve);

        // Génération du numéro d'inscription
        if (savedEleve.getDossierAdministratif().getNumeroInscription() == null) {
            String numeroInscription = generateNumeroInscription(savedEleve);
            savedEleve.getDossierAdministratif().setNumeroInscription(numeroInscription);
            eleveRepository.save(savedEleve);
        }

        return savedEleve;
    }

    private String generateNumeroInscription(Eleve eleve) {
        String filiereCode = eleve.getFiliere() != null ?
                eleve.getFiliere().getCode() : "NONE";
        int year = Year.now().getValue();
        Long eleveId = eleve.getId();
        return String.format("%s-%d-%d", filiereCode, year, eleveId);
    }

    public void deleteEleve(Long id) {
        eleveRepository.deleteById(id);
    }

    public void inscrireCours(Long eleveId, Long coursId, CoursRepository coursRepository) {
        Optional<Eleve> eleveOpt = eleveRepository.findById(eleveId);
        Optional<Cours> coursOpt = coursRepository.findById(coursId);

        if (eleveOpt.isPresent() && coursOpt.isPresent()) {
            Eleve eleve = eleveOpt.get();
            Cours cours = coursOpt.get();
            eleve.getCours().add(cours);
            eleveRepository.save(eleve);
        }
    }

    public void desinscrireCours(Long eleveId, Long coursId, CoursRepository coursRepository) {
        Optional<Eleve> eleveOpt = eleveRepository.findById(eleveId);
        Optional<Cours> coursOpt = coursRepository.findById(coursId);

        if (eleveOpt.isPresent() && coursOpt.isPresent()) {
            Eleve eleve = eleveOpt.get();
            Cours cours = coursOpt.get();
            eleve.getCours().remove(cours);
            eleveRepository.save(eleve);
        }
    }
}
