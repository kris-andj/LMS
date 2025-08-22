package com.example.biblioteka.controller;

import com.example.biblioteka.model.Izdavac;
import com.example.biblioteka.service.IzdavacService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/izdavaci")
public class IzdavacController {

    private final IzdavacService izdavacService;

    public IzdavacController(IzdavacService izdavacService) {
        this.izdavacService = izdavacService;
    }

    // GET /izdavaci
    @GetMapping
    public String lista(Model model) {
        model.addAttribute("izdavaci", izdavacService.pronadjiSveIzdavace());
        return "izdavaci/lista";
    }

    // GET /izdavaci/dodaj
    @GetMapping("/dodaj")
    public String dodajForm(Model model) {
        model.addAttribute("izdavac", new Izdavac());
        return "izdavaci/dodaj";
    }

    // POST /izdavaci/sacuvaj
    @PostMapping("/sacuvaj")
    public String sacuvaj(@ModelAttribute Izdavac izdavac) {
        izdavacService.sacuvajIzdavaca(izdavac);
        return "redirect:/izdavaci";
    }

    // GET /izdavaci/izmeni/{id}
    @GetMapping("/izmeni/{id}")
    public String izmeniForm(@PathVariable Long id, Model model) {
        izdavacService.pronadjiIzdavacaPoId(id)
                .ifPresent(i -> model.addAttribute("izdavac", i));
        return "izdavaci/izmeni";
    }

    // POST /izdavaci/azuriraj/{id}
    @PostMapping("/azuriraj/{id}")
    public String azuriraj(@PathVariable Long id,
                           @ModelAttribute Izdavac izdavac) {
        izdavac.setId(id);
        izdavacService.sacuvajIzdavaca(izdavac);
        return "redirect:/izdavaci";
    }

    // GET /izdavaci/obrisi/{id}
    @GetMapping("/obrisi/{id}")
    public String obrisi(@PathVariable Long id) {
        izdavacService.obrisiIzdavaca(id);
        return "redirect:/izdavaci";
    }
}