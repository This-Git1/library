package com.rs.library.service;

import com.rs.library.dto.BookRequestDTO;
import com.rs.library.model.Book;
import com.rs.library.repository.Repository;

import java.util.List;

public class LibraryService implements IService {
    private final Repository repository;

    public LibraryService(Repository repository) {
        this.repository = repository;
    }


    @Override
    public void addBook(BookRequestDTO bookDTO) {
        repository.save(
                new Book(
                        bookDTO.title(),
                        bookDTO.author(),
                        bookDTO.genre()
                ));
    }

    @Override
    public Book getBookById(int id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    @Override
    public boolean removeBook(int id) {
        return repository.delete(id);
    }
}
