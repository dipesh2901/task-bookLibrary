package com.example.demo.service;
import com.example.demo.entity.Books;
import com.example.demo.entity.Locations;
import com.example.demo.entity.BooksInventory;
import com.example.demo.repository.BooksRepository;
import com.example.demo.repository.LocationsRepository;
import com.example.demo.repository.BooksInventoryRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.mockito.Mockito.*;

class BooksServiceImplTest {

    @Mock private BooksRepository booksRepository;
    @Mock private LocationsRepository locationsRepository;
    @Mock private BooksInventoryRepository booksInventoryRepository;

    @InjectMocks private BooksServiceImpl booksService;

    public BooksServiceImplTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void addBookToLocation_savesInventory() {
        Books book = new Books();
        book.setId(1);
        book.setName("Harry Potter");

        Locations loc = new Locations();
        loc.setId(1);
        loc.setName("Fifth Avenue");

        when(booksRepository.findByName("Harry Potter")).thenReturn(Optional.of(book));
        when(locationsRepository.findById(1)).thenReturn(Optional.of(loc));
        when(booksInventoryRepository.findByBook_IdAndLocation_Id(1, 1))
                .thenReturn(Optional.empty());

        booksService.addBookToLocation(1, "Harry Potter", 5);

        verify(booksInventoryRepository).save(any(BooksInventory.class));
    }
}
