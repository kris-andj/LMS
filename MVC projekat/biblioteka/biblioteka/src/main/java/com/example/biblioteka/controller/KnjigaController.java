package com.example.biblioteka.controller;

import com.example.biblioteka.model.Autor;
import com.example.biblioteka.model.Izdavac;
import com.example.biblioteka.model.Knjiga;
import com.example.biblioteka.service.AutorService;
import com.example.biblioteka.service.IzdavacService;
import com.example.biblioteka.service.KnjigaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

import java.beans.PropertyEditorSupport;

@Controller
@RequestMapping("/knjige")
public class KnjigaController {

    private final KnjigaService knjigaService;
    private final AutorService autorService;
    private final IzdavacService izdavacService;

    public KnjigaController(KnjigaService knjigaService,
                            AutorService autorService,
                            IzdavacService izdavacService) {
        this.knjigaService = knjigaService;
        this.autorService = autorService;
        this.izdavacService = izdavacService;
    }


    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(Autor.class, new PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                Long id = Long.valueOf(text);
                Autor a = autorService.pronadjiAutoraPoId(id).orElse(null);
                setValue(a);
            }
        });
        binder.registerCustomEditor(Izdavac.class, new PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                Long id = Long.valueOf(text);
                Izdavac i = izdavacService.pronadjiIzdavacaPoId(id).orElse(null);
                setValue(i);
            }
        });
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("knjige", knjigaService.pronadjiSveKnjige());
        return "knjige/lista";
    }

    @GetMapping("/dodaj")
    public String dodajForm(Model model) {
        model.addAttribute("knjiga", new Knjiga());
        model.addAttribute("autori", autorService.pronadjiSveAutore());
        model.addAttribute("izdavaci", izdavacService.pronadjiSveIzdavace());
        return "knjige/dodaj";
    }

    @PostMapping("/sacuvaj")
    public String sacuvaj(@ModelAttribute Knjiga knjiga) {
        knjigaService.sacuvajKnjigu(knjiga);
        return "redirect:/knjige";
    }

    @GetMapping("/izmeni/{id}")
    public String izmeniForm(@PathVariable Long id, Model model) {
        knjigaService.pronadjiKnjiguPoId(id).ifPresent(k -> {
            model.addAttribute("knjiga", k);
            model.addAttribute("autori", autorService.pronadjiSveAutore());
            model.addAttribute("izdavaci", izdavacService.pronadjiSveIzdavace());
        });
        return "knjige/izmeni";
    }

    @PostMapping("/azuriraj/{id}")
    public String azuriraj(@PathVariable Long id,
                           @ModelAttribute Knjiga knjiga) {
        knjiga.setId(id);
        knjigaService.sacuvajKnjigu(knjiga);
        return "redirect:/knjige";
    }

    @GetMapping("/obrisi/{id}")
    public String obrisi(@PathVariable Long id) {
        knjigaService.obrisiKnjigu(id);
        return "redirect:/knjige";
    }
}