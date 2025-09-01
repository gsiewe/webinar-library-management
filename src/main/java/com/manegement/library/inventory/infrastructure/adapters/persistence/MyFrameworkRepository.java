package com.manegement.library.inventory.infrastructure.adapters.persistence;

import com.manegement.library.inventory.domain.model.Book;
import com.manegement.library.inventory.domain.model.BookStatus;
import com.manegement.library.inventory.domain.ports.outbound.BookRepository;
import org.hibernate.annotations.Comment;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBooleanProperty;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class MyFrameworkRepository implements BookRepository {
    @Override
    public Book save(Book book) {

    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return Optional.empty();
    }

    @Override
    public Optional<Book> findById(String id) {
        return Optional.empty();
    }

    @Override
    public List<Book> findByStatus(BookStatus status) {
        return List.of();
    }

    @Override
    public List<Book> findByTitleContainingOrAuthorContaining(String title, String author) {
        return List.of();
    }

    @Override
    public boolean existsByIsbn(String isbn) {
        return false;
    }

    @Override
    public List<Book> findAll() {
        return List.of();
    }
}
