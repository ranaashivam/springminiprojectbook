package com.shivam.readingtracker.controller;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.shivam.readingtracker.model.getAllBooks;

@RestController
public class Books {

    private List<getAllBooks> books = new ArrayList<>();

    @GetMapping("/book")
    public List<getAllBooks> getBooks() {

        return books;
    }

    @PostMapping("/books")
    public String addBook(@RequestBody getAllBooks book) {
        books.add(book);
        return "Book added successfully: " + book.getTitle();
    }

}


