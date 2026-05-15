package com.example.tp_library.service;


import com.example.tp_library.entity.Book;
import com.example.tp_library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    public Book getBookById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }

    public Book createBook(Book book) {
        return repository.save(book);
    }

    public Book updateBook(Long id, Book newBook) {
        Book old = getBookById(id);

        old.setTitle(newBook.getTitle());
        old.setAuthor(newBook.getAuthor());
        old.setPages(newBook.getPages());
        old.setPrice(newBook.getPrice());

        return repository.save(old);
    }

    public void deleteBook(Long id) {
        repository.deleteById(id);
    }

    public List<Book> searchByTitle(String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }

    public List<Book> searchByAuthor(String author) {
        return repository.findByAuthorContainingIgnoreCase(author);
    }
}

