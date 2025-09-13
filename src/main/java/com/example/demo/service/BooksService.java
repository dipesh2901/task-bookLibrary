package com.example.demo.service;

import com.example.demo.dto.AddBooksToLocationsRequest;
import com.example.demo.dto.BookResponse;

public interface BooksService {
    void addBookToLocation(Integer locationId, AddBooksToLocationsRequest request);
    BookResponse getBookDetails(Long bookId);
}
