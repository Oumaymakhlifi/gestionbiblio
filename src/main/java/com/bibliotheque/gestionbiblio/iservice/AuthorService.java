package com.bibliotheque.gestionbiblio.iservice;

import com.bibliotheque.gestionbiblio.entity.Author;
import java.util.List;
import java.util.Optional;

public interface AuthorService {
    Author save(Author author);
    Author update(Long id, Author author);
    void delete(Long id);
    Optional<Author> findById(Long id);
    List<Author> findAll();
}
