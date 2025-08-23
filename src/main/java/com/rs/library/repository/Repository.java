package com.rs.library.repository;

import com.rs.library.model.Book;

import java.util.List;
import java.util.Optional;

public interface Repository {
        Book save(Book book);
        Optional<Book> findById(int id);
        List<Book> findAll();
        boolean delete(int id);
}
