package com.rs.library.service;

import com.rs.library.dto.BookRequestDTO;
import com.rs.library.model.Book;
import java.util.List;

public interface IService {
    void addBook(BookRequestDTO book);
    Book getBookById(int id);
    List<Book> getAllBooks();
    boolean removeBook(int id);
}

