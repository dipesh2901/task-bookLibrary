package com.example.demo.service;

import com.example.demo.dto.AddBooksToLocationsRequest;
import com.example.demo.dto.BookResponse;
import com.example.demo.dto.LocationResponse;
import com.example.demo.entity.Books;
import com.example.demo.entity.Locations;
import com.example.demo.entity.BooksInventory;
import com.example.demo.repository.BooksRepository;
import com.example.demo.repository.LocationsRepository;
import com.example.demo.repository.BooksInventoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BooksServiceImpl implements BooksService {

    private final BooksRepository booksRepository;
    private final LocationsRepository locationsRepository;
    private final BooksInventoryRepository booksInventoryRepository;

    public BooksServiceImpl(BooksRepository booksRepository,
                            LocationsRepository locationsRepository,
                            BooksInventoryRepository booksInventoryRepository) {
        this.booksRepository = booksRepository;
        this.locationsRepository = locationsRepository;
        this.booksInventoryRepository = booksInventoryRepository;
    }

    @Override
    public void addBookToLocation(Integer locationId, AddBooksToLocationsRequest request) {
        Books book = booksRepository.findByName(request.getBookName())
                .orElseGet(() -> booksRepository.save(new Books(null, request.getBookName(), null)));

        Locations location = locationsRepository.findById(locationId)
                .orElseThrow(() -> new RuntimeException("Location not found"));

        Optional<BooksInventory> existingInventory =
                booksInventoryRepository.findByBook_IdAndLocation_Id(book.getId(), location.getId());

        if (existingInventory.isPresent()) {
            BooksInventory inventory = existingInventory.get();
            inventory.setAvailableQty(inventory.getAvailableQty() + request.getQuantity());
            booksInventoryRepository.save(inventory);
        } else {
            BooksInventory inventory = new BooksInventory(null, book, location, request.getQuantity());
            booksInventoryRepository.save(inventory);
        }
    }

    @Override
    public BookResponse getBookDetails(Long bookId) {
        Books book = booksRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        List<BooksInventory> inventories =
                booksInventoryRepository.findByBook_IdAndAvailableQtyGreaterThan(bookId, 0);

        List<LocationResponse> locationResponses = inventories.stream()
                .map(inv -> new LocationResponse(
                        inv.getLocation().getId(),
                        inv.getLocation().getName(),
                        inv.getAvailableQty()
                ))
                .collect(Collectors.toList());

        return new BookResponse(book.getId(), book.getName(), locationResponses);
    }
}
