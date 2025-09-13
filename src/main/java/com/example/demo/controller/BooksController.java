package com.example.demo.controller;

import com.example.demo.dto.AddBooksToLocationsRequest;
import com.example.demo.dto.BookResponse;
import com.example.demo.service.BooksService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BooksController {

    private final BooksService booksService;

    public BooksController(BooksService booksService) {
        this.booksService = booksService;
    }

    @PostMapping("/{locationId}/add")
    public ResponseEntity<String> addBookToLocation(
            @PathVariable Integer locationId,
            @RequestBody AddBooksToLocationsRequest request) {

        booksService.addBookToLocation(locationId, request);
        return ResponseEntity.ok("Book added successfully to location " + locationId);
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<BookResponse> getBookDetails(@PathVariable Long bookId) {
        return ResponseEntity.ok(booksService.getBookDetails(bookId));
    }
}
