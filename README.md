# Library Project

Простое Java-приложение для управления коллекцией книг через HTTP API.  
Позволяет добавлять, просматривать и удалять книги.
Приложение разворачивается на **Apache Tomcat 11.0.10** и использует `jakarta.servlet-api`.

---

## Технологии
- Java 17
- Maven
- Jackson (JSON)
- Jakarta Servlet API
- Apache Tomcat 11.0.10
- HTTP API

---

## Основные зависимости (Maven)
- `jakarta.servlet-api`
- `com.fasterxml.jackson.core:jackson-databind`

---

## Функциональность
- Получение списка всех книг
- Получение книги по ID
- Добавление новой книги
- Удаление книги по ID

---

## Эндпоинты API

| Метод | Эндпоинт | Описание | Body (JSON) |
|-------|----------|----------|-------------|
| GET   | `/library/books` | Получить список всех книг | — |
| GET   | `/library/books/{id}` | Получить книгу по ID | — |
| POST  | `/library/books` | Добавить новую книгу | ```json { "title": "Название книги", "author": "Автор", "genre": "History" } ``` |
| DELETE | `/library/books/{id}` | Удалить книгу по ID | — |



