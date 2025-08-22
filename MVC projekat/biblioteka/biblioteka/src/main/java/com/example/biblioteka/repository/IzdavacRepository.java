package com.example.biblioteka.repository;

import com.example.biblioteka.model.Izdavac;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class IzdavacRepository {
    private final List<Izdavac> izdavaci = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public List<Izdavac> findAll() {
        return new ArrayList<>(izdavaci);
    }
    public Optional<Izdavac> findById(Long id) {
        return izdavaci.stream().filter(i -> i.getId().equals(id)).findFirst();
    }
    public Izdavac save(Izdavac izdavac) {
        if (izdavac.getId() == null) {
            izdavac.setId(counter.getAndIncrement());
        }
        izdavaci.removeIf(i -> i.getId().equals(izdavac.getId()));
        izdavaci.add(izdavac);
        return izdavac;
    }
    public void deleteById(Long id) {
        izdavaci.removeIf(i -> i.getId().equals(id));
    }
}