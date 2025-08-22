package com.example.biblioteka.service;

import com.example.biblioteka.model.Clan;
import com.example.biblioteka.repository.ClanRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClanService {
    private final ClanRepository repo;
    public ClanService(ClanRepository repo) {
        this.repo = repo;
    }
    public List<Clan> pronadjiSveClanove() {
        return repo.findAll();
    }
    public Optional<Clan> pronadjiClanaPoId(Long id) {
        return repo.findById(id);
    }
    public Clan sacuvajClana(Clan clan) {
        return repo.save(clan);
    }
    public void obrisiClana(Long id) {
        repo.deleteById(id);
    }
}