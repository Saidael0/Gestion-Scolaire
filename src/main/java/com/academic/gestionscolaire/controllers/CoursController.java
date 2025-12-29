package com.academic.gestionscolaire.controllers;

import com.academic.gestionscolaire.entities.Cours;
import com.academic.gestionscolaire.services.CoursService;
import com.academic.gestionscolaire.services.FiliereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cours")
public class CoursController {

    @Autowired
    private CoursService coursService;

    @Autowired
    private FiliereService filiereService;

    @GetMapping
    public String listCours(Model model) {
        model.addAttribute("cours", coursService.getAllCours());
        return "cours/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("cours", new Cours());
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "cours/form";
    }

    @PostMapping("/save")
    public String saveCours(@ModelAttribute Cours cours,
                            @RequestParam(required = false) Long filiereId) {
        if (filiereId != null) {
            filiereService.getFiliereById(filiereId)
                    .ifPresent(cours::setFiliere);
        }
        coursService.saveCours(cours);
        return "redirect:/cours";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        coursService.getCoursById(id).ifPresent(cours -> {
            model.addAttribute("cours", cours);
            model.addAttribute("filieres", filiereService.getAllFilieres());
        });
        return "cours/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteCours(@PathVariable Long id) {
        coursService.deleteCours(id);
        return "redirect:/cours";
    }
}
