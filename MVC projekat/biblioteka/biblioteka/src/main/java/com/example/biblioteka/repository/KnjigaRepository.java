package com.example.biblioteka.repository;

import com.example.biblioteka.model.Knjiga;

import com.example.biblioteka.model.Knjiga;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class KnjigaRepository {
    private final List<Knjiga> knjige = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public List<Knjiga> findAll() {
        return new ArrayList<>(knjige);
    }
    public Optional<Knjiga> findById(Long id) {
        return knjige.stream().filter(k -> k.getId().equals(id)).findFirst();
    }
    public Knjiga save(Knjiga knjiga) {
        if (knjiga.getId() == null) {
            knjiga.setId(counter.getAndIncrement());
        }
        knjige.removeIf(k -> k.getId().equals(knjiga.getId()));
        knjige.add(knjiga);
        return knjiga;
    }
    public void deleteById(Long id) {
        knjige.removeIf(k -> k.getId().equals(id));
    }
}