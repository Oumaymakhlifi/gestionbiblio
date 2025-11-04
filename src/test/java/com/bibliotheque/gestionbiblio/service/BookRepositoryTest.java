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
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository; // ✅ ajout du repository pour Author

    @Test
    void testSaveBook() {
        // given
        Author author = new Author();
        author.setName("Victor Hugo");
        author = authorRepository.save(author); // ✅ enregistrer l'auteur d'abord

        Book book = new Book();
        book.setTitle("Les Misérables");
        book.setIsbn("ISBN-001");
        book.setAuthor(author); // ✅ on donne un objet Author

        // when
        Book savedBook = bookRepository.save(book);

        // then
        assertThat(savedBook.getId()).isNotNull();
        assertThat(savedBook.getAuthor().getName()).isEqualTo("Victor Hugo");
        assertThat(savedBook.getTitle()).isEqualTo("Les Misérables");
    }

    @Test
    void testFindBookById() {
        Author author = new Author();
        author.setName("George Orwell");
        author = authorRepository.save(author);

        Book book = new Book();
        book.setTitle("1984");
        book.setIsbn("ISBN-002");
        book.setAuthor(author);
        Book saved = bookRepository.save(book);

        Book found = bookRepository.findById(saved.getId()).orElse(null);

        assertThat(found).isNotNull();
        assertThat(found.getTitle()).isEqualTo("1984");
        assertThat(found.getAuthor().getName()).isEqualTo("George Orwell");
    }
}
