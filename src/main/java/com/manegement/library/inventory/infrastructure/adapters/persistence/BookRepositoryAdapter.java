package com.manegement.library.inventory.infrastructure.adapters.persistence;

import com.manegement.library.inventory.domain.model.Book;
import com.manegement.library.inventory.domain.model.BookStatus;
import com.manegement.library.inventory.domain.ports.outbound.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBooleanProperty;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@ConditionalOnBooleanProperty(name = "app.adapters.persistence.jpa.enabled", havingValue = "true", matchIfMissing = true)
public class BookRepositoryAdapter implements BookRepository {

    private final BookJpaRepository jpaRepository;

    @Override
    public Book save(Book book) {
        BookJpaEntity entity = toEntity(book);
        BookJpaEntity savedEntity = jpaRepository.save(entity);
        return toDomain(savedEntity);
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return jpaRepository.findByIsbn(isbn).map(this::toDomain);
    }

    @Override
    public Optional<Book> findById(String id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<Book> findByStatus(BookStatus status) {
        return jpaRepository.findByStatus(status).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Book> findByTitleContainingOrAuthorContaining(String title, String author) {
        return jpaRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(title, author)
                .stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByIsbn(String isbn) {
        return jpaRepository.existsByIsbn(isbn);
    }

    @Override
    public List<Book> findAll() {
        return jpaRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    // Mapping methods
    private BookJpaEntity toEntity(Book book) {
        return BookJpaEntity.builder()
                .id(book.getId())
                .isbn(book.getIsbn())
                .title(book.getTitle())
                .author(book.getAuthor())
                .publisher(book.getPublisher())
                .publicationYear(book.getPublicationYear())
                .location(book.getLocation())
                .status(book.getStatus())
                .lastStatusChange(book.getLastStatusChange())
                .lastBorrowerId(book.getLastBorrowerId())
                .build();
    }

    // Model View Controller : View et les modifications de l'état du modèle et sera reflected dans le modèle
    // Controller, Service, Repository : layer architecture

    // l'architecture hexagonale : le modèle est indépendant de la technologie
    // rendre la logique métier indépendante de la technologie (base de données, framework, etc.)

    private Book toDomain(BookJpaEntity entity) {
        return Book.builder()
                .id(entity.getId())
                .isbn(entity.getIsbn())
                .title(entity.getTitle())
                .author(entity.getAuthor())
                .publisher(entity.getPublisher())
                .publicationYear(entity.getPublicationYear())
                .location(entity.getLocation())
                .status(entity.getStatus())
                .lastStatusChange(entity.getLastStatusChange())
                .lastBorrowerId(entity.getLastBorrowerId())
                .build();
    }
}
