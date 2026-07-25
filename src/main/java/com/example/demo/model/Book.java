package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.persistence.Lob;
import jakarta.persistence.Column;


@Entity
@Table(name = "book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long book_id;

    @NotBlank(message = "Book Title Required")
    private String title;

    @NotBlank(message = "Author Required")
    private String author;

    @NotBlank(message = "ISBN Required")
    @Column(unique = true)
    private String isbn;

    private String description;

    @Min(value = 1, message = "Price must be greater than zero")
    private double price;

    private int quantity;
    
    @Lob
    @Column(columnDefinition = "LONGBLOB")
    @JsonIgnore
    private byte[] image;
  

    @ManyToOne
    @JoinColumn(name = "seller_id")
    @JsonIgnoreProperties({"books"})
    private Users seller;

    @ManyToOne
    @JoinColumn(name = "category_id")
    @JsonIgnoreProperties({"books"})
    private Category category;
    
    

    public Book() {
    }

    public Book(Long book_id,
            String title,
            String author,
            String isbn,
            String description,
            double price,
            int quantity,
            byte[] image,
            Users seller,
            Category category) {

    this.book_id = book_id;
    this.title = title;
    this.author = author;
    this.isbn = isbn;
    this.description = description;
    this.price = price;
    this.quantity = quantity;
    this.image = image;
    this.seller = seller;
    this.category = category;
}

    public Long getBook_id() {
        return book_id;
    }

    public void setBook_id(Long book_id) {
        this.book_id = book_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }
    public Users getSeller() {
        return seller;
    }

    public void setSeller(Users seller) {
        this.seller = seller;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}