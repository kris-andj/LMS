package com.example.biblioteka.repository;

import com.example.biblioteka.model.Autor;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class AutorRepository {
    private final List<Autor> autori = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public List<Autor> findAll() {
        return new ArrayList<>(autori);
    }
    public Optional<Autor> findById(Long id) {
        return autori.stream().filter(a -> a.getId().equals(id)).findFirst();
    }
    public Autor save(Autor autor) {
        if (autor.getId() == null) {
            autor.setId(counter.getAndIncrement());
        }
        autori.removeIf(a -> a.getId().equals(autor.getId()));
        autori.add(autor);
        return autor;
    }
    public void deleteById(Long id) {
        autori.removeIf(a -> a.getId().equals(id));
    }
}