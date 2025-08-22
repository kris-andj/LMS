package com.example.biblioteka.service;

import com.example.biblioteka.model.Izdavac;
import com.example.biblioteka.repository.IzdavacRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IzdavacService {
    private final IzdavacRepository repo;
    public IzdavacService(IzdavacRepository repo) {
        this.repo = repo;
    }
    public List<Izdavac> pronadjiSveIzdavace() {
        return repo.findAll();
    }
    public Optional<Izdavac> pronadjiIzdavacaPoId(Long id) {
        return repo.findById(id);
    }
    public Izdavac sacuvajIzdavaca(Izdavac izdavac) {
        return repo.save(izdavac);
    }
    public void obrisiIzdavaca(Long id) {
        repo.deleteById(id);
    }
}