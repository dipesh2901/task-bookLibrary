package com.example.demo.dto;

import lombok.Data;

@Data
public class AddBooksToLocationsRequest {
    private String bookName;
    private int quantity;
}
