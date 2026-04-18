package com.example.demo.service.impl;

import com.example.demo.dto.request.BookCreateDTO;
import com.example.demo.dto.request.BookUpdateStockDTO;
import com.example.demo.dto.response.BookResponseDTO;
import com.example.demo.entity.Book;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.BookRepository;
import com.example.demo.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    private static final String UPLOAD_DIR = "uploads";

    @Override
    public BookResponseDTO createBook(BookCreateDTO dto) {
        try {
            String fileName = null;

            MultipartFile coverImage = dto.getCoverImage();
            if (coverImage != null && !coverImage.isEmpty()) {
                Path uploadPath = Paths.get(UPLOAD_DIR);

                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                String originalFilename = StringUtils.cleanPath(coverImage.getOriginalFilename());
                String extension = "";

                int lastDot = originalFilename.lastIndexOf(".");
                if (lastDot >= 0) {
                    extension = originalFilename.substring(lastDot);
                }

                fileName = UUID.randomUUID() + extension;

                Path filePath = uploadPath.resolve(fileName);
                Files.copy(coverImage.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            }

            Book book = Book.builder()
                    .title(dto.getTitle())
                    .author(dto.getAuthor())
                    .stock(dto.getStock())
                    .coverUrl(fileName != null ? "uploads/" + fileName : null)
                    .build();

            Book savedBook = bookRepository.save(book);

            return BookResponseDTO.builder()
                    .id(savedBook.getId())
                    .title(savedBook.getTitle())
                    .author(savedBook.getAuthor())
                    .stock(savedBook.getStock())
                    .coverUrl(savedBook.getCoverUrl())
                    .build();

        } catch (IOException e) {
            throw new RuntimeException("Lỗi khi upload ảnh bìa: " + e.getMessage());
        }
    }

     @Override
    public String updateBook(Long id, BookUpdateStockDTO dto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book with id " + id + " not found"));

        book.setStock(dto.getStock());
        bookRepository.save(book);

        return "Book stock updated successfully";
    }

     @Override
    public BookResponseDTO getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book with id " + id + " not found"));

        return BookResponseDTO.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .stock(book.getStock())
                .coverUrl(book.getCoverUrl())
                .build();
    }

    @Override
    public List<BookResponseDTO> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(book -> BookResponseDTO.builder()
                        .id(book.getId())
                        .title(book.getTitle())
                        .author(book.getAuthor())
                        .stock(book.getStock())
                        .coverUrl(book.getCoverUrl())
                        .build())
                .toList();
    }

    
}