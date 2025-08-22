package com.example.biblioteka.repository;

import com.example.biblioteka.model.Pozajmica;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PozajmicaRepository {
    private final List<Pozajmica> pozajmice = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public List<Pozajmica> findAll() {
        return new ArrayList<>(pozajmice);
    }
    public Optional<Pozajmica> findById(Long id) {
        return pozajmice.stream().filter(p -> p.getId().equals(id)).findFirst();
    }
    public Pozajmica save(Pozajmica p) {
        if (p.getId() == null) {
            p.setId(counter.getAndIncrement());
        }
        pozajmice.removeIf(x -> x.getId().equals(p.getId()));
        pozajmice.add(p);
        return p;
    }
    public void deleteById(Long id) {
        pozajmice.removeIf(p -> p.getId().equals(id));
    }
}