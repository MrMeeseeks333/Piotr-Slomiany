package dao;

import model.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BookDAO {
    private final List<Book> books = new ArrayList<>();
    private int nextId = 1;

    public Book addBook(String title, String author, String category) {
        Book book = new Book(nextId++, title, author, category, "Available");
        books.add(book);
        return book;
    }

    public Book findById(int bookId) {
        return books.stream()
                .filter(book -> book.getBookId() == bookId)
                .findFirst()
                .orElse(null);
    }

    public List<Book> searchBooks(String keyword) {
        String safeKeyword = keyword.toLowerCase();
        return books.stream()
                .filter(book -> book.getTitle().toLowerCase().contains(safeKeyword)
                        || book.getAuthor().toLowerCase().contains(safeKeyword)
                        || book.getCategory().toLowerCase().contains(safeKeyword))
                .collect(Collectors.toList());
    }

    public List<Book> getAllBooks() {
        return books;
    }
}
