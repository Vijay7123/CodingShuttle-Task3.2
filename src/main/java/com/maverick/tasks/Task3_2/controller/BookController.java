package com.maverick.tasks.Task3_2.controller;

import com.maverick.tasks.Task3_2.dtos.BookDTO;
import com.maverick.tasks.Task3_2.services.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    // CREATE BOOK
    @PostMapping("/createBook")
    public ResponseEntity<BookDTO> createBook(@Valid @RequestBody BookDTO bookDTO) {
        return ResponseEntity.status(201).body(bookService.createBook(bookDTO));
    }

    // GET ALL BOOKS
    @GetMapping("/getAllBooks")
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    // GET BOOK BY ID
    @GetMapping("/{id}")
    public ResponseEntity<BookDTO> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    // UPDATE BOOK
    @PutMapping("/{id}")
    public ResponseEntity<BookDTO> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookDTO bookDTO) {
        return ResponseEntity.ok(bookService.updateBook(id, bookDTO));
    }

    // DELETE BOOK
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteBook(@PathVariable Long id) {

        return ResponseEntity.ok( bookService.deleteBook(id));
    }

    // SEARCH BY TITLE
    @GetMapping("/book-search")
    public ResponseEntity<List<BookDTO>> findByTitle(@RequestParam String title) {
        return ResponseEntity.ok(bookService.findBooksByTitle(title));
    }

    // BOOKS PUBLISHED AFTER DATE
    @GetMapping("/published-after")
    public ResponseEntity<List<BookDTO>> findBooksPublishedAfter(
            @RequestParam @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDateTime date) {
        return ResponseEntity.ok(bookService.findBooksPublishedAfter(date));
    }

    // BOOKS BY AUTHOR
    @GetMapping("/author/{authorId}")
    public ResponseEntity<List<BookDTO>> getBooksByAuthor(@PathVariable Long authorId) {
        return ResponseEntity.ok(bookService.getBooksByAuthor(authorId));
    }

}
