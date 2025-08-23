package com.rs.library.service;

import com.rs.library.model.Book;
import java.util.List;

public interface IService {
    void addBook(Book book);
    Book getBookById(int id);
    List<Book> getAllBooks();
    boolean removeBook(int id);
}

