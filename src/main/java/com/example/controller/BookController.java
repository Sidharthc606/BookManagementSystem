package com.example.controller;

import com.example.entity.Book;
import com.example.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Integer id) {
        return bookService.getBookById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Integer id, @RequestBody Book book) {
        return bookService.updateBook(id, book).orElse(null);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Integer id) {
        return bookService.deleteBook(id) ? "Deleted" : "Book not found";
    }

    @GetMapping("/search")
    public List<Book> getBooksByAuthor(@RequestParam String author) {
        return bookService.getBooksByAuthor(author);
    }

    @GetMapping("/filter")
    public List<Book> getBooksCheaperThan(@RequestParam Double price) {
        return bookService.getBooksCheaperThan(price);
    }

    // Bonus
    @GetMapping("/count")
    public int getTotalBooks() {
        return bookService.getTotalBooks();
    }

    @GetMapping("/most-expensive")
    public Book getMostExpensiveBook() {
        return bookService.getMostExpensiveBook().orElse(null);
    }
}
