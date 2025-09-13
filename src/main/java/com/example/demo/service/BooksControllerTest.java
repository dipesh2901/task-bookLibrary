package com.example.demo.service;

import com.example.demo.service.BooksService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class BooksControllerTest {

    private MockMvc mockMvc;
    private BooksService booksService;

    @BeforeEach
    void setup() {
        booksService = Mockito.mock(BooksService.class);
        mockMvc = MockMvcBuilders.standaloneSetup(new BooksController(booksService)).build();
    }

    @Test
    void addBookToLocation_returnsOk() throws Exception {
        String json = "{ \"bookName\": \"Harry Potter\", \"quantity\": 5 }";

        mockMvc.perform(post("/locations/1/books")
                        .contentType("application/json")
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(content().string("Book added/updated at location 1"));
    }
}

