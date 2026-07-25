package com.example.demo.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.model.Book;
import com.example.demo.model.Category;
import com.example.demo.model.Users;
import com.example.demo.service.BookService;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    // Add Book with Image
    @PostMapping(value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Book addBook(

            @RequestParam String title,
            @RequestParam String author,
            @RequestParam String isbn,
            @RequestParam String description,
            @RequestParam double price,
            @RequestParam int quantity,
            @RequestParam Long sellerId,
            @RequestParam Long categoryId,
            @RequestParam MultipartFile image

    ) throws IOException {

        Book book = new Book();

        book.setTitle(title);
        book.setAuthor(author);
        book.setIsbn(isbn);
        book.setDescription(description);
        book.setPrice(price);
        book.setQuantity(quantity);

        // Save Image as Blob
        book.setImage(image.getBytes());

        Users seller = new Users();
        seller.setUserId(sellerId);
        book.setSeller(seller);

        Category category = new Category();
        category.setCategoryId(categoryId);
        book.setCategory(category);

        return bookService.addBook(book);
    }

    // Get Book By Id
    @GetMapping("/{bookId}")
    public Book getBookById(@PathVariable Long bookId) {
        return bookService.getBookById(bookId);
    }

    // Get All Books
    @GetMapping("/all")
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // Update Book
    @PutMapping(value="/update/{bookId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Book updateBook(
            @PathVariable Long bookId,
            @RequestParam String title,
            @RequestParam String author,
            @RequestParam String isbn,
            @RequestParam String description,
            @RequestParam double price,
            @RequestParam int quantity,
            @RequestParam Long sellerId,
            @RequestParam Long categoryId,
            @RequestParam(required = false) MultipartFile image

    ) throws IOException {

        Book book = new Book();

        book.setTitle(title);
        book.setAuthor(author);
        book.setIsbn(isbn);
        book.setDescription(description);
        book.setPrice(price);
        book.setQuantity(quantity);

        if (image != null && !image.isEmpty()) {
            book.setImage(image.getBytes());
        }

        Users seller = new Users();
        seller.setUserId(sellerId);
        book.setSeller(seller);

        Category category = new Category();
        category.setCategoryId(categoryId);
        book.setCategory(category);

        return bookService.updateBook(bookId, book);
    }

    // Delete Book
    @DeleteMapping("/delete/{bookId}")
    public String deleteBook(@PathVariable Long bookId) {

        bookService.deleteBook(bookId);

        return "Book Deleted Successfully";
    }

    // Get Books By Category
    @GetMapping("/category/{categoryId}")
    public List<Book> getBooksByCategory(@PathVariable Long categoryId) {

        return bookService.searchBookByCategory(categoryId);
    }

    // Get Books By Seller
    @GetMapping("/seller/{userId}")
    public List<Book> getBooksBySeller(@PathVariable Long userId) {

        return bookService.searchBookBySeller(userId);
    }

    // Search By Title
    @GetMapping("/title/{title}")
    public List<Book> searchBookByTitle(@PathVariable String title) {

        return bookService.searchBookByTitle(title);
    }

    // Total Books
    @GetMapping("/count")
    public long getBookCount() {

        return bookService.getBookCount();
    }

    // Return Image
    @GetMapping("/image/{bookId}")
    public ResponseEntity<byte[]> getBookImage(@PathVariable Long bookId) {

        Book book = bookService.getBookById(bookId);

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(book.getImage());
    }

}