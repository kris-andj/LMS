package com.example.biblioteka.model;

import java.time.LocalDate;

public class Clan {
    private Long id;
    private String ime;
    private String prezime;
    private String email;
    private String telefon;
    private LocalDate datumUclanjenja;

    public Clan() {}
    public Clan(Long id, String ime, String prezime, String email,
                String telefon, LocalDate datumUclanjenja) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
        this.telefon = telefon;
        this.datumUclanjenja = datumUclanjenja;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getIme() { return ime; }
    public void setIme(String ime) { this.ime = ime; }
    public String getPrezime() { return prezime; }
    public void setPrezime(String prezime) { this.prezime = prezime; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }
    public LocalDate getDatumUclanjenja() { return datumUclanjenja; }
    public void setDatumUclanjenja(LocalDate datumUclanjenja) {
        this.datumUclanjenja = datumUclanjenja;
    }
}