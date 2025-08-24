package com.rs.library.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rs.library.model.Book;
import com.rs.library.service.LibraryService;

import java.util.Map;

public class LibraryController {
    private final LibraryService service;
    private final ObjectMapper mapper;

    public LibraryController(LibraryService libraryService, ObjectMapper mapper) {
        this.service = libraryService;
        this.mapper = mapper;
    }

    public String handleGet(String pathInfo) {
        try {
            if (pathInfo == null || "/".equals(pathInfo)) {
                return mapper.writeValueAsString(service.getAllBooks());
            }

            if (pathInfo.startsWith("/") && pathInfo.length() > 1) {
                int id = Integer.parseInt(pathInfo.substring(1));
                Book book = service.getBookById(id);
                if (book != null) {
                    return mapper.writeValueAsString(book);
                }
                return error("Book not found");
            }

            return error("Invalid endpoint");
        } catch (Exception e) {
            return error("Internal server error: " + e.getMessage());
        }
    }


    private String error(String message) {
        try {
            return mapper.writeValueAsString(Map.of("error", message));
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize error JSON", e);
        }
    }
}
