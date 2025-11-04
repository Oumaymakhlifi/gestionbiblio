package com.bibliotheque.gestionbiblio.service;

import com.bibliotheque.gestionbiblio.entity.Author;
import com.bibliotheque.gestionbiblio.entity.Book;
import com.bibliotheque.gestionbiblio.iservice.BookService;
import com.bibliotheque.gestionbiblio.repository.AuthorRepository;
import com.bibliotheque.gestionbiblio.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepo;
    private final AuthorRepository authorRepo;

    @Override
    public Book save(Book book) {
        if (book.getAuthor() == null || book.getAuthor().getId() == null)
            throw new RuntimeException("Author is required");
        Author a = authorRepo.findById(book.getAuthor().getId())
                .orElseThrow(() -> new RuntimeException("Author not found"));
        book.setAuthor(a);
        return bookRepo.save(book);
    }

    @Override
    public Book update(Long id, Book book) {
        Book existing = bookRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        existing.setTitle(book.getTitle());
        existing.setIsbn(book.getIsbn());
        if (book.getAuthor() != null && book.getAuthor().getId() != null) {
            Author a = authorRepo.findById(book.getAuthor().getId())
                    .orElseThrow(() -> new RuntimeException("Author not found"));
            existing.setAuthor(a);
        }
        return bookRepo.save(existing);
    }

    @Override
    public void delete(Long id) {
        bookRepo.deleteById(id);
    }

    @Override
    public Optional<Book> findById(Long id) {
        return bookRepo.findById(id);
    }

    @Override
    public List<Book> findAll() {
        return bookRepo.findAll();
    }

    @Override
    public List<Book> searchByTitle(String q) {
        return bookRepo.findByTitleContainingIgnoreCase(q);
    }
}
