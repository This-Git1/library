package com.rs.library.dto;

import com.rs.library.model.Genre;

public record BookRequestDTO(String title, String author, Genre genre) {
}
