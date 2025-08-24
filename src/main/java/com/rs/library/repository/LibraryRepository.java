package com.rs.library.repository;

import com.rs.library.model.Book;
import com.rs.library.model.Genre;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Репозиторий для управления коллекцией книг в библиотеке.
 * <p>
 * Этот класс реализует паттерн Singleton с ленивой инициализацией через внутренний
 * статический класс {@link Holder}, что гарантирует потокобезопасный доступ к экземпляру.
 * <p>
 * Хранение книг осуществляется в {@link ConcurrentHashMap}, что позволяет безопасно
 * работать с коллекцией в многопоточной среде.
 */
public class LibraryRepository implements Repository {
    private final Map<Integer, Book> storage;

    private LibraryRepository() {
        storage = new ConcurrentHashMap<>();

        // ✅ Добавим тестовые данные при старте
        save(new Book("The Lord of the Rings", "J.R.R. Tolkien", Genre.FANTASY));
        save(new Book("Clean Code", "Robert C. Martin", Genre.PROGRAMMING));
    }

    /**
     * Внутренний статический класс для реализации ленивого Singleton.
     * <p>
     * Экземпляр создаётся только при первом вызове {@link #getInstance()}.
     */
    private static class Holder {
        private static final LibraryRepository INSTANCE = new LibraryRepository();
    }

    public static LibraryRepository getInstance() {
        return Holder.INSTANCE;
    }

    /**
     * Сохраняет книгу в репозитории.
     * <p>
     * Если книга с таким же идентификатором уже существует, она будет заменена.
     *
     * @param book книга для сохранения
     * @return сохранённая книга
     * @throws IllegalArgumentException если книга равна {@code null}
     */
    @Override
    public Book save(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }
        storage.put(book.getId(), book);
        return book;
    }

    /**
     * Ищет книгу по уникальному идентификатору.
     *
     * @param id идентификатор книги
     * @return {@link Optional} с найденной книгой или пустой, если книга не найдена
     */
    @Override
    public Optional<Book> findById(int id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public boolean delete(int id) {
        return storage.remove(id) != null;
    }
}

