package com.example.service;

import com.example.entity.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class BookService {
    private static final List<Book> books = new ArrayList<>();
    private static final AtomicInteger counter = new AtomicInteger(1);

    public List<Book> getAllBooks() {
        return books;
    }

    public Optional<Book> getBookById(Integer id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    public Book addBook(Book book) {
        book.setId(counter.getAndIncrement());
        books.add(book);
        return book;
    }

    public Optional<Book> updateBook(Integer id, Book bookDetails) {
        return getBookById(id).map(book -> {
            book.setTitle(bookDetails.getTitle());
            book.setAuthor(bookDetails.getAuthor());
            book.setPrice(bookDetails.getPrice());
            return book;
        });
    }

    public boolean deleteBook(Integer id) {
        return books.removeIf(b -> b.getId().equals(id));
    }

    public List<Book> getBooksByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    public List<Book> getBooksCheaperThan(Double price) {
        return books.stream()
                .filter(b -> b.getPrice() < price)
                .collect(Collectors.toList());
    }

    public int getTotalBooks() {
        return books.size();
    }

    public Optional<Book> getMostExpensiveBook() {
        return books.stream().max(Comparator.comparingDouble(Book::getPrice));
    }
}
