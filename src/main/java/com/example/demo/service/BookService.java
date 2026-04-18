package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.request.BookCreateDTO;
import com.example.demo.dto.request.BookUpdateStockDTO;
import com.example.demo.dto.response.BookResponseDTO;

public interface BookService {
    BookResponseDTO createBook(BookCreateDTO dto);
    String updateBook(Long id, BookUpdateStockDTO dto);
    BookResponseDTO getBookById(Long id);
    List<BookResponseDTO> getAllBooks();
}