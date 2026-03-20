package model;

public class Book {
    private int bookId;
    private String title;
    private String author;
    private String category;
    private String status;

    public Book(int bookId, String title, String author, String category, String status) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.status = status;
    }

    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public String getStatus() { return status; }

    public boolean isAvailable() {
        return "Available".equalsIgnoreCase(status);
    }

    public void markOnLoan() {
        this.status = "OnLoan";
    }

    public void markAvailable() {
        this.status = "Available";
    }

    @Override
    public String toString() {
        return "Book{id=" + bookId + ", title='" + title + "', author='" + author +
                "', category='" + category + "', status='" + status + "'}";
    }
}
