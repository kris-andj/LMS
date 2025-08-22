package com.example.biblioteka.controller;

import com.example.biblioteka.model.Clan;
import com.example.biblioteka.service.ClanService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clanovi")
public class ClanController {
    private final ClanService clanService;
    public ClanController(ClanService clanService) {
        this.clanService = clanService;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("clanovi",
                clanService.pronadjiSveClanove());
        return "clanovi/lista";
    }

    @GetMapping("/dodaj")
    public String dodajForm(Model model) {
        model.addAttribute("clan", new Clan());
        return "clanovi/dodaj";
    }

    @PostMapping("/sacuvaj")
    public String sacuvaj(@ModelAttribute Clan clan) {
        clanService.sacuvajClana(clan);
        return "redirect:/clanovi";
    }

    @GetMapping("/izmeni/{id}")
    public String izmeniForm(@PathVariable Long id,
                             Model model) {
        Clan c =
                clanService.pronadjiClanaPoId(id).orElseThrow();
        model.addAttribute("clan", c);
        return "clanovi/izmeni";
    }

    @PostMapping("/azuriraj/{id}")
    public String azuriraj(@PathVariable Long id,
                           @ModelAttribute Clan clan) {
        clan.setId(id);
        clanService.sacuvajClana(clan);
        return "redirect:/clanovi";
    }

    @GetMapping("/obrisi/{id}")
    public String obrisi(@PathVariable Long id) {
        clanService.obrisiClana(id);
        return "redirect:/clanovi";
    }
}
