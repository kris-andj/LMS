package com.example.biblioteka.model;

import java.time.LocalDate;

public class Knjiga {
    private Long id;
    private String naslov;
    private String isbn;
    private LocalDate datumIzdavanja;
    private Autor autor;
    private Izdavac izdavac;

    public Knjiga() {}
    public Knjiga(Long id, String naslov, String isbn,
                  LocalDate datumIzdavanja,
                  Autor autor, Izdavac izdavac) {
        this.id = id;
        this.naslov = naslov;
        this.isbn = isbn;
        this.datumIzdavanja = datumIzdavanja;
        this.autor = autor;
        this.izdavac = izdavac;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNaslov() { return naslov; }
    public void setNaslov(String naslov) { this.naslov = naslov; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public LocalDate getDatumIzdavanja() { return datumIzdavanja; }
    public void setDatumIzdavanja(LocalDate datumIzdavanja) {
        this.datumIzdavanja = datumIzdavanja;
    }
    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }
    public Izdavac getIzdavac() { return izdavac; }
    public void setIzdavac(Izdavac izdavac) { this.izdavac = izdavac; }
}