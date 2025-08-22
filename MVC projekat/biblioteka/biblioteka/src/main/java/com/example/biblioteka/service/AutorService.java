package com.example.biblioteka.service;

import com.example.biblioteka.model.Autor;
import com.example.biblioteka.repository.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AutorService {
    private final AutorRepository repo;
    public AutorService(AutorRepository repo) {
        this.repo = repo;
    }
    public List<Autor> pronadjiSveAutore() {
        return repo.findAll();
    }
    public Optional<Autor> pronadjiAutoraPoId(Long id) {
        return repo.findById(id);
    }
    public Autor sacuvajAutora(Autor autor) {
        return repo.save(autor);
    }
    public void obrisiAutora(Long id) {
        repo.deleteById(id);
    }
}
