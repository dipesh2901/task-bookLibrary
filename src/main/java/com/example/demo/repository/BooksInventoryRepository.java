package com.example.demo.repository;

import com.example.demo.entity.BooksInventory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BooksInventoryRepository extends JpaRepository<BooksInventory, Long> {
    Optional<BooksInventory> findByBook_IdAndLocation_Id(Long bookId, Integer locationId);

    List<BooksInventory> findByBook_IdAndAvailableQtyGreaterThan(Long bookId, int qty);
}
