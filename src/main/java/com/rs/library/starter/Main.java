package com.rs.library.starter;

import static java.lang.System.out;

import com.rs.library.model.Book;
import com.rs.library.model.Genre;
import com.rs.library.repository.LibraryRepository;
import com.rs.library.service.IService;
import com.rs.library.service.LibraryService;

import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {
        // Получаем singleton-репозиторий
        LibraryRepository libraryservice = LibraryRepository.getInstance();

        // Передаем зависимость в service
        IService libraryService = new LibraryService(libraryservice);

        // Создаем книги
        Book book1 = new Book("1984", "George Orwell", Genre.FICTION);
        Book book2 = new Book("Clean Code", "Robert C. Martin", Genre.NON_FICTION);
        Book book3 = new Book("The Hobbit", "J.R.R. Tolkien", Genre.FANTASY);

        // Добавляем книги в репозиторий
        libraryservice.save(book1);
        libraryservice.save(book2);
        libraryservice.save(book3);

        out.println("=== Все книги после добавления ===");
        List<Book> allBooks = libraryservice.findAll();
        allBooks.forEach(out::println);

        // Поиск книги по id
        int searchId = book2.getId();
        Optional<Book> foundBook = libraryservice.findById(searchId);
        System.out.println("\n=== Результат поиска книги с id = " + searchId + " ===");
        foundBook.ifPresent(out::println);

        // Удаление книги
        int deleteId = book1.getId();
        boolean deleted = libraryservice.delete(deleteId);
        out.println("\nКнига с id = " + deleteId + (deleted ? " успешно удалена" : " не найдена"));

        out.println("\n=== Все книги после удаления ===");
        libraryservice.findAll().forEach(out::println);
    }
}
