package com.example.biblioteka.service;

import com.example.biblioteka.model.Pozajmica;
import com.example.biblioteka.repository.PozajmicaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PozajmicaService {
    private final PozajmicaRepository repo;
    public PozajmicaService(PozajmicaRepository repo) {
        this.repo = repo;
    }
    public List<Pozajmica> pronadjiSvePozajmice() {
        return repo.findAll();
    }
    public Optional<Pozajmica> pronadjiPozajmicuPoId(Long id) {
        return repo.findById(id);
    }
    public Pozajmica sacuvajPozajmicu(Pozajmica p) {
        return repo.save(p);
    }
    public void obrisiPozajmicu(Long id) {
        repo.deleteById(id);
    }
}
