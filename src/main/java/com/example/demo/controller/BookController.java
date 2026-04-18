package com.example.demo.controller;

import com.example.demo.dto.request.BookCreateDTO;
import com.example.demo.dto.request.BookUpdateStockDTO;
import com.example.demo.dto.response.BookResponseDTO;
import com.example.demo.service.BookService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;


    @GetMapping
    public ResponseEntity<List<BookResponseDTO>> getAllBook() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }
    

    @PostMapping
    public ResponseEntity<BookResponseDTO> createBook(@ModelAttribute BookCreateDTO dto) {
        return new ResponseEntity<>(bookService.createBook(dto), HttpStatus.CREATED);
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<?> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateStockDTO dto
    ) {
        return ResponseEntity.ok(bookService.updateBook(id, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }


}