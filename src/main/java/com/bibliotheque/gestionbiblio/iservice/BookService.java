package com.bibliotheque.gestionbiblio.iservice;

import com.bibliotheque.gestionbiblio.entity.Book;
import java.util.List;
import java.util.Optional;

public interface BookService {
    Book save(Book book);
    Book update(Long id, Book book);
    void delete(Long id);
    Optional<Book> findById(Long id);
    List<Book> findAll();
    List<Book> searchByTitle(String q);
}
