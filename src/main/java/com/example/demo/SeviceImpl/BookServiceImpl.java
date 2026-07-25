package com.example.demo.SeviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Book;
import com.example.demo.model.Category;
import com.example.demo.model.Users;
import com.example.demo.repo.BookRepository;
import com.example.demo.repo.CategoryRepository;
import com.example.demo.repo.UsersRepository;
import com.example.demo.service.BookService;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private UsersRepository userRepository;

    // Add Book
    @Override
    public Book addBook(Book book) {

        Users seller = userRepository.findById(book.getSeller().getUserId())
                .orElseThrow(() -> new RuntimeException("Seller not found"));

        Category category = categoryRepository.findById(book.getCategory().getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        book.setSeller(seller);
        book.setCategory(category);

        return bookRepository.save(book);
    }

    // Update Book
    @Override
    public Book updateBook(Long book_id, Book book) {

        Book existingBook = bookRepository.findById(book_id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setIsbn(book.getIsbn());
        existingBook.setDescription(book.getDescription());
        existingBook.setPrice(book.getPrice());
        existingBook.setQuantity(book.getQuantity());

        // Update image only if a new image is uploaded
        if (book.getImage() != null && book.getImage().length > 0) {
            existingBook.setImage(book.getImage());
        }

        Users seller = userRepository.findById(book.getSeller().getUserId())
                .orElseThrow(() -> new RuntimeException("Seller not found"));

        existingBook.setSeller(seller);

        Category category = categoryRepository.findById(book.getCategory().getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        existingBook.setCategory(category);

        return bookRepository.save(existingBook);
    }

    // Delete Book
    @Override
    public void deleteBook(Long book_id) {

        Book book = bookRepository.findById(book_id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        bookRepository.delete(book);
    }

    // Get Book By Id
    @Override
    public Book getBookById(Long book_id) {

        return bookRepository.findById(book_id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }

    // Get All Books
    @Override
    public List<Book> getAllBooks() {

        return bookRepository.findAll();
    }

    // Search By Title
    @Override
    public List<Book> searchBookByTitle(String title) {

        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    // Search By Author
    @Override
    public List<Book> searchBookByAuthor(String author) {

        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }

    // Search By Category
    @Override
    public List<Book> searchBookByCategory(Long categoryId) {

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        return bookRepository.findByCategory(category);
    }

    // Search By Seller
    @Override
    public List<Book> searchBookBySeller(Long userId) {

        Users seller = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Seller not found"));

        return bookRepository.findBySeller(seller);
    }

    @Override
    public long getBookCount() {

        return bookRepository.count();
    }

}