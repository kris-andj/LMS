package com.example.biblioteka.model;

import java.time.LocalDate;

public class Pozajmica {
    private Long id;
    private Knjiga knjiga;
    private Clan clan;
    private LocalDate datumPozajmice;
    private LocalDate datumVracanja;
    private LocalDate stvarniDatumVracanja;

    public Pozajmica() {}
    public Pozajmica(Long id, Knjiga knjiga, Clan clan,
                     LocalDate datumPozajmice,
                     LocalDate datumVracanja,
                     LocalDate stvarniDatumVracanja) {
        this.id = id;
        this.knjiga = knjiga;
        this.clan = clan;
        this.datumPozajmice = datumPozajmice;
        this.datumVracanja = datumVracanja;
        this.stvarniDatumVracanja = stvarniDatumVracanja;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Knjiga getKnjiga() { return knjiga; }
    public void setKnjiga(Knjiga knjiga) { this.knjiga = knjiga; }
    public Clan getClan() { return clan; }
    public void setClan(Clan clan) { this.clan = clan; }
    public LocalDate getDatumPozajmice() { return datumPozajmice; }
    public void setDatumPozajmice(LocalDate datumPozajmice) {
        this.datumPozajmice = datumPozajmice;
    }
    public LocalDate getDatumVracanja() { return datumVracanja; }
    public void setDatumVracanja(LocalDate datumVracanja) {
        this.datumVracanja = datumVracanja;
    }
    public LocalDate getStvarniDatumVracanja() {
        return stvarniDatumVracanja;
    }
    public void setStvarniDatumVracanja(LocalDate stvarniDatumVracanja) {
        this.stvarniDatumVracanja = stvarniDatumVracanja;
    }
}