package com.example.biblioteka.controller;

import com.example.biblioteka.model.Autor;
import com.example.biblioteka.service.AutorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/autori")
public class AutorController {
    private final AutorService autorService;
    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    // GET  /autori
    @GetMapping
    public String lista(Model model) {
        model.addAttribute("autori", autorService.pronadjiSveAutore());
        return "autori/lista";
    }

    // GET  /autori/dodaj
    @GetMapping("/dodaj")
    public String dodajForm(Model model) {
        model.addAttribute("autor", new Autor());
        return "autori/dodaj";
    }

    // POST /autori/sacuvaj
    @PostMapping("/sacuvaj")
    public String sacuvaj(@ModelAttribute Autor autor) {
        autorService.sacuvajAutora(autor);
        return "redirect:/autori";
    }

    // GET  /autori/izmeni/{id}
    @GetMapping("/izmeni/{id}")
    public String izmeniForm(@PathVariable Long id, Model model) {
        Autor a = autorService.pronadjiAutoraPoId(id)
                .orElseThrow();
        model.addAttribute("autor", a);
        return "autori/izmeni";
    }

    // POST /autori/azuriraj/{id}
    @PostMapping("/azuriraj/{id}")
    public String azuriraj(@PathVariable Long id,
                           @ModelAttribute Autor autor) {
        autor.setId(id);
        autorService.sacuvajAutora(autor);
        return "redirect:/autori";
    }

    // GET  /autori/obrisi/{id}
    @GetMapping("/obrisi/{id}")
    public String obrisi(@PathVariable Long id) {
        autorService.obrisiAutora(id);
        return "redirect:/autori";
    }
}