package com.academic.gestionscolaire.controllers;

import com.academic.gestionscolaire.entities.Eleve;
import com.academic.gestionscolaire.repositories.CoursRepository;
import com.academic.gestionscolaire.services.EleveService;
import com.academic.gestionscolaire.services.FiliereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/eleves")
public class EleveController {

    @Autowired
    private EleveService eleveService;

    @Autowired
    private FiliereService filiereService;

    @Autowired
    private CoursRepository coursRepository;

    @GetMapping
    public String listEleves(Model model) {
        model.addAttribute("eleves", eleveService.getAllEleves());
        return "eleves/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("eleve", new Eleve());
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "eleves/form";
    }

    @PostMapping("/save")
    public String saveEleve(@ModelAttribute Eleve eleve,
                            @RequestParam(required = false) Long filiereId) {
        if (filiereId != null) {
            filiereService.getFiliereById(filiereId)
                    .ifPresent(eleve::setFiliere);
        }
        eleveService.saveEleve(eleve);
        return "redirect:/eleves";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        eleveService.getEleveById(id).ifPresent(eleve -> {
            model.addAttribute("eleve", eleve);
            model.addAttribute("filieres", filiereService.getAllFilieres());
        });
        return "eleves/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteEleve(@PathVariable Long id) {
        eleveService.deleteEleve(id);
        return "redirect:/eleves";
    }

    @GetMapping("/details/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        eleveService.getEleveById(id).ifPresent(eleve -> {
            model.addAttribute("eleve", eleve);
            model.addAttribute("availableCours", coursRepository.findAll());
        });
        return "eleves/details";
    }

    @PostMapping("/{id}/inscrire-cours")
    public String inscrireCours(@PathVariable Long id,
                                @RequestParam Long coursId) {
        eleveService.inscrireCours(id, coursId, coursRepository);
        return "redirect:/eleves/details/" + id;
    }

    @GetMapping("/{id}/desinscrire-cours/{coursId}")
    public String desinscrireCours(@PathVariable Long id,
                                   @PathVariable Long coursId) {
        eleveService.desinscrireCours(id, coursId, coursRepository);
        return "redirect:/eleves/details/" + id;
    }
}
