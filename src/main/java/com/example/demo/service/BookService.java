package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Book;

public interface BookService {

	Book addBook(Book book);
	
	Book updateBook(Long book_id, Book book);
	
	void deleteBook(Long book_id);
	
	
	
	Book getBookById(Long book_id);
	
	List<Book> getAllBooks();
	
	List<Book> searchBookByTitle(String title);
	
	List<Book> searchBookByAuthor(String author);
	
	List<Book> searchBookByCategory(Long categoryId);
	
	List<Book> searchBookBySeller(Long userId);
	
	long getBookCount();
}
