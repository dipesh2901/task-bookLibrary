package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class BookResponse {
    private Long id;
    private String name;
    private List<LocationResponse> locations;
}
