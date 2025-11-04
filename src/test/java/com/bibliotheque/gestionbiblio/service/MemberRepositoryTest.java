package com.bibliotheque.gestionbiblio.service;

import com.bibliotheque.gestionbiblio.entity.Author;
import com.bibliotheque.gestionbiblio.entity.Book;
import com.bibliotheque.gestionbiblio.repository.AuthorRepository;
import com.bibliotheque.gestionbiblio.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BookRepositoryintegrationTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Test
    void testSaveBook() {
        // given
        Author author = Author.builder()
                .name("Victor Hugo")
                .build();
        authorRepository.save(author);

        Book book = Book.builder()
                .title("Les Misérables")
                .isbn("ISBN-001")
                .author(author)
                .build();

        // when
        Book savedBook = bookRepository.save(book);

        // then
        assertThat(savedBook.getId()).isNotNull();
        assertThat(savedBook.getTitle()).isEqualTo("Les Misérables");
        assertThat(savedBook.getAuthor().getName()).isEqualTo("Victor Hugo");
    }

    @Test
    void testFindBookById() {
        Author author = Author.builder()
                .name("George Orwell")
                .build();
        authorRepository.save(author);

        Book book = Book.builder()
                .title("1984")
                .isbn("ISBN-002")
                .author(author)
                .build();

        Book saved = bookRepository.save(book);

        Book found = bookRepository.findById(saved.getId()).orElse(null);

        assertThat(found).isNotNull();
        assertThat(found.getTitle()).isEqualTo("1984");
        assertThat(found.getAuthor().getName()).isEqualTo("George Orwell");
    }
}
