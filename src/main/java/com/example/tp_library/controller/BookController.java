package com.example.tp_library.controller;



import com.example.tp_library.entity.Book;
import com.example.tp_library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return service.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id) {
        return service.getBookById(id);
    }

    @PostMapping
    public Book create(@Valid @RequestBody Book book) {
        return service.createBook(book);
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id,
                       @Valid @RequestBody Book book) {
        return service.updateBook(id, book);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteBook(id);
        return "Book deleted";
    }

    @GetMapping("/search/title")
    public List<Book> searchTitle(@RequestParam String title) {
        return service.searchByTitle(title);
    }

    @GetMapping("/search/author")
    public List<Book> searchAuthor(@RequestParam String author) {
        return service.searchByAuthor(author);
    }
}

