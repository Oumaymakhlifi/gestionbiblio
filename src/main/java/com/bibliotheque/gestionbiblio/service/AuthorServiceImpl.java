package com.bibliotheque.gestionbiblio.service;

import com.bibliotheque.gestionbiblio.entity.Author;
import com.bibliotheque.gestionbiblio.iservice.AuthorService;
import com.bibliotheque.gestionbiblio.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepo;

    @Override
    public Author save(Author author) {
        return authorRepo.save(author);
    }

    @Override
    public Author update(Long id, Author author) {
        Author existing = authorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        existing.setName(author.getName());
        return authorRepo.save(existing);
    }

    @Override
    public void delete(Long id) {
        authorRepo.deleteById(id);
    }

    @Override
    public Optional<Author> findById(Long id) {
        return authorRepo.findById(id);
    }

    @Override
    public List<Author> findAll() {
        return authorRepo.findAll();
    }
}
