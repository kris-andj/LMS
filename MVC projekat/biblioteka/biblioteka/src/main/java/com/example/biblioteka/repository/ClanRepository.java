package com.example.biblioteka.repository;

import com.example.biblioteka.model.Clan;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ClanRepository {
    private final List<Clan> clanovi = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public List<Clan> findAll() {
        return new ArrayList<>(clanovi);
    }
    public Optional<Clan> findById(Long id) {
        return clanovi.stream().filter(c -> c.getId().equals(id)).findFirst();
    }
    public Clan save(Clan clan) {
        if (clan.getId() == null) {
            clan.setId(counter.getAndIncrement());
        }
        clanovi.removeIf(c -> c.getId().equals(clan.getId()));
        clanovi.add(clan);
        return clan;
    }
    public void deleteById(Long id) {
        clanovi.removeIf(c -> c.getId().equals(id));
    }
}