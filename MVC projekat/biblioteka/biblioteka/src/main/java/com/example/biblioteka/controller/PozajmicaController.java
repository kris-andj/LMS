package com.example.biblioteka.controller;

import com.example.biblioteka.model.Clan;
import com.example.biblioteka.model.Knjiga;
import com.example.biblioteka.model.Pozajmica;
import com.example.biblioteka.service.ClanService;
import com.example.biblioteka.service.KnjigaService;
import com.example.biblioteka.service.PozajmicaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pozajmice")
public class PozajmicaController {
    private final PozajmicaService pozajmicaService;
    private final KnjigaService knjigaService;
    private final ClanService clanService;

    public PozajmicaController(
            PozajmicaService pozajmicaService,
            KnjigaService knjigaService,
            ClanService clanService
    ) {
        this.pozajmicaService = pozajmicaService;
        this.knjigaService = knjigaService;
        this.clanService = clanService;
    }

    // GET /pozajmice
    @GetMapping
    public String lista(Model model) {
        model.addAttribute("pozajmice", pozajmicaService.pronadjiSvePozajmice());
        return "pozajmice/lista";
    }

    // GET /pozajmice/dodaj
    @GetMapping("/dodaj")
    public String dodajForm(Model model) {
        model.addAttribute("pozajmica", new Pozajmica());
        model.addAttribute("knjige", knjigaService.pronadjiSveKnjige());
        model.addAttribute("clanovi", clanService.pronadjiSveClanove());
        return "pozajmice/dodaj";
    }

    // POST /pozajmice/sacuvaj
    @PostMapping("/sacuvaj")
    public String sacuvaj(
            @ModelAttribute Pozajmica pozajmica,
            @RequestParam("knjigaId") Long knjigaId,
            @RequestParam("clanId") Long clanId
    ) {
        Knjiga k = knjigaService.pronadjiKnjiguPoId(knjigaId).orElseThrow();
        Clan c    = clanService.pronadjiClanaPoId(clanId).orElseThrow();
        pozajmica.setKnjiga(k);
        pozajmica.setClan(c);
        pozajmicaService.sacuvajPozajmicu(pozajmica);
        return "redirect:/pozajmice";
    }

    // GET /pozajmice/izmeni/{id}
    @GetMapping("/izmeni/{id}")
    public String izmeniForm(@PathVariable Long id, Model model) {
        pozajmicaService.pronadjiPozajmicuPoId(id).ifPresent(p -> {
            model.addAttribute("pozajmica", p);
            model.addAttribute("knjige", knjigaService.pronadjiSveKnjige());
            model.addAttribute("clanovi", clanService.pronadjiSveClanove());
        });
        return "pozajmice/izmeni";
    }

    // POST /pozajmice/azuriraj/{id}
    @PostMapping("/azuriraj/{id}")
    public String azuriraj(
            @PathVariable Long id,
            @ModelAttribute Pozajmica pozajmica,
            @RequestParam("knjigaId") Long knjigaId,
            @RequestParam("clanId") Long clanId
    ) {
        Knjiga k = knjigaService.pronadjiKnjiguPoId(knjigaId).orElseThrow();
        Clan c    = clanService.pronadjiClanaPoId(clanId).orElseThrow();
        pozajmica.setId(id);
        pozajmica.setKnjiga(k);
        pozajmica.setClan(c);
        pozajmicaService.sacuvajPozajmicu(pozajmica);
        return "redirect:/pozajmice";
    }

    // GET /pozajmice/obrisi/{id}
    @GetMapping("/obrisi/{id}")
    public String obrisi(@PathVariable Long id) {
        pozajmicaService.obrisiPozajmicu(id);
        return "redirect:/pozajmice";
    }
}