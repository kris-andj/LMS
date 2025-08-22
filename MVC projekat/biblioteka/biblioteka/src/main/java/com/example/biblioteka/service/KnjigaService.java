package com.example.biblioteka.service;

import com.example.biblioteka.model.Knjiga;
import com.example.biblioteka.repository.KnjigaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class KnjigaService {
    private final KnjigaRepository repo;
    public KnjigaService(KnjigaRepository repo) {
        this.repo = repo;
    }
    public List<Knjiga> pronadjiSveKnjige() {
        return repo.findAll();
    }
    public Optional<Knjiga> pronadjiKnjiguPoId(Long id) {
        return repo.findById(id);
    }
    public Knjiga sacuvajKnjigu(Knjiga knjiga) {
        return repo.save(knjiga);
    }
    public void obrisiKnjigu(Long id) {
        repo.deleteById(id);
    }
}