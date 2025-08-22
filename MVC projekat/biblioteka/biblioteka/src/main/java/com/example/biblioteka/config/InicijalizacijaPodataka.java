package com.example.biblioteka.config;

import com.example.biblioteka.model.Autor;
import com.example.biblioteka.model.Clan;
import com.example.biblioteka.model.Izdavac;
import com.example.biblioteka.model.Knjiga;
import com.example.biblioteka.service.AutorService;
import com.example.biblioteka.service.ClanService;
import com.example.biblioteka.service.IzdavacService;
import com.example.biblioteka.service.KnjigaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class InicijalizacijaPodataka implements CommandLineRunner {
    private final AutorService autorService;
    private final IzdavacService izdavacService;
    private final KnjigaService knjigaService;
    private final ClanService clanService;

    public InicijalizacijaPodataka(
            AutorService autorService,
            IzdavacService izdavacService,
            KnjigaService knjigaService,
            ClanService clanService
    ) {
        this.autorService = autorService;
        this.izdavacService = izdavacService;
        this.knjigaService = knjigaService;
        this.clanService = clanService;
    }

    @Override
    public void run(String... args) {
        Autor a1 = new Autor(null, "Ivo", "Andrić", "srpski");
        Autor a2 = new Autor(null, "Meša", "Selimović", "bosanski");
        autorService.sacuvajAutora(a1);
        autorService.sacuvajAutora(a2);

        Izdavac i1 = new Izdavac(null, "Prosveta",
                "Beograd, Srbija", "info@prosveta.rs");
        Izdavac i2 = new Izdavac(null, "Vulkan",
                "Beograd, Srbija", "info@vulkan.rs");
        izdavacService.sacuvajIzdavaca(i1);
        izdavacService.sacuvajIzdavaca(i2);

        Knjiga k1 = new Knjiga(
                null,
                "Na Drini ćuprija",
                "978-86-07-01234-5",
                LocalDate.of(1945, 3, 1),
                a1, i1
        );
        Knjiga k2 = new Knjiga(
                null,
                "Tvrđava",
                "978-86-07-05678-9",
                LocalDate.of(1970, 5, 15),
                a2, i2
        );
        Knjiga k3 = new Knjiga(null,
                "Travnička hronika",
                "978-86-07-02445-7",
                LocalDate.of(1945, 1, 10),
                a1, i1);
        Knjiga k4 = new Knjiga(null,
                "Derviš i smrt",
                "978-86-07-02705-9",
                LocalDate.of(1975, 1, 1),
                a2, i2);
        Knjiga k5 = new Knjiga(null,
                "Prokleta avlija",
                "978-86-07-03012-0",
                LocalDate.of(1954, 2, 5),
                a1, i2);

        knjigaService.sacuvajKnjigu(k1);
        knjigaService.sacuvajKnjigu(k2);
        knjigaService.sacuvajKnjigu(k3);
        knjigaService.sacuvajKnjigu(k4);
        knjigaService.sacuvajKnjigu(k5);

        Clan c1 = new Clan(
                null,
                "Petar",
                "Petrović",
                "petar.petrovic@gmail.com",
                "063123456",
                LocalDate.of(2023, 1, 15)
        );
        Clan c2 = new Clan(
                null,
                "Jelena",
                "Jovanović",
                "jelena.jovanovic@gmail.com",
                "064987654",
                LocalDate.of(2023, 3, 22)
        );
        clanService.sacuvajClana(c1);
        clanService.sacuvajClana(c2);
    }
}