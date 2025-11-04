package com.bibliotheque.gestionbiblio.repository;

import com.bibliotheque.gestionbiblio.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
