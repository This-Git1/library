package com.rs.library.model;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Класс, представляющий книгу в библиотеке.
 * <p>
 * Этот класс является immutable (неизменяемым) — все поля final, кроме создания новых экземпляров
 * с изменённым жанром через метод {@link #setGenre(Genre)}.
 * <p>
 * Генерация уникального идентификатора книги происходит с использованием {@link AtomicInteger}, что обеспечивает
 * потокобезопасность при создании объектов.
 */
public final class Book implements IBook {

    /** Генератор уникальных идентификаторов для всех книг. */
    private static final AtomicInteger idGenerator;

    static {
        idGenerator = new AtomicInteger(1);
    }

    private final int id;
    private final String title;
    private final String author;
    private final Genre genre;

    public Book(String title, String author) {
        this(title, author, Genre.UNKNOWN);
    }

    public Book(String title, String author, Genre genre) {
        this.id = idGenerator.getAndIncrement();
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    /**
     * Приватный конструктор для создания нового экземпляра книги
     * на основе существующей, с возможностью изменения жанра.
     *
     * @param book исходная книга
     * @param genre новый жанр книги
     */
    private Book(Book book, Genre genre) {
        this.id = book.id;
        this.title = book.title;
        this.author = book.author;
        this.genre = genre;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getAuthor() {
        return author;
    }

    public Genre getGenre() {
        return genre;
    }

    /**
     * Создаёт новый объект книги с изменённым жанром.
     * <p>
     * Класс {@link Book} immutable, поэтому изменения возвращают новый объект.
     *
     * @param genre новый жанр книги
     * @return новая книга с указанным жанром
     */
    public Book setGenre(Genre genre) {
        return new Book(this, genre);
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", genre=" + genre +
                '}';
    }
}
