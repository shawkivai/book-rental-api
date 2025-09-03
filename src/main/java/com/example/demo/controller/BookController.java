package com.example.demo.controller;

import com.example.demo.model.Book;
import com.example.demo.model.ApiResponse;
import com.example.demo.service.BookService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public ApiResponse<List<Book>> getBooks(@RequestParam(required = false) Long userId) {
        List<Book> books = userId != null ? bookService.getBooksByUserId(userId) : bookService.getAllBooks();
        return ApiResponse.success("Books retrieved successfully", books);
    }

    @PostMapping
    public ApiResponse<Book> createBook(@RequestBody @Valid Book book) {
        Book savedBook = bookService.saveBook(book);
        return ApiResponse.success("Book created successfully", savedBook);
    }

    @PutMapping("/{id}")
    public ApiResponse<Book> updateBook(@PathVariable Long id, @RequestBody @Valid Book book) {
        Book updatedBook = bookService.updateBook(id, book);
        return ApiResponse.success("Book updated successfully", updatedBook);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ApiResponse.success("Book deleted successfully");
    }
}
