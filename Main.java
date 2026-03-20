import dao.BookDAO;
import dao.MemberDAO;
import dao.LoanDAO;
import model.Book;
import model.Member;
import service.LibraryService;
import util.InputHelper;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        BookDAO bookDAO = new BookDAO();
        MemberDAO memberDAO = new MemberDAO();
        LoanDAO loanDAO = new LoanDAO();
        LibraryService libraryService = new LibraryService(bookDAO, memberDAO, loanDAO);

        seedDemoData(bookDAO, memberDAO);

        boolean running = true;
        while (running) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Register member");
            System.out.println("2. Add book");
            System.out.println("3. Search books");
            System.out.println("4. Borrow book");
            System.out.println("5. Return book");
            System.out.println("6. View current loans");
            System.out.println("0. Exit");

            int choice = InputHelper.readInt(scanner, "Choose an option: ");

            switch (choice) {
                case 1 -> {
                    String name = InputHelper.readNonEmpty(scanner, "Enter member name: ");
                    String email = InputHelper.readNonEmpty(scanner, "Enter email: ");
                    String phone = InputHelper.readNonEmpty(scanner, "Enter phone: ");
                    Member member = memberDAO.registerMember(name, email, phone);
                    System.out.println("Member registered with ID: " + member.getMemberId());
                }
                case 2 -> {
                    String title = InputHelper.readNonEmpty(scanner, "Enter title: ");
                    String author = InputHelper.readNonEmpty(scanner, "Enter author: ");
                    String category = InputHelper.readNonEmpty(scanner, "Enter category: ");
                    Book book = bookDAO.addBook(title, author, category);
                    System.out.println("Book added with ID: " + book.getBookId());
                }
                case 3 -> {
                    String keyword = InputHelper.readNonEmpty(scanner, "Enter keyword: ");
                    List<Book> matches = bookDAO.searchBooks(keyword);
                    if (matches.isEmpty()) {
                        System.out.println("No books found.");
                    } else {
                        for (Book book : matches) {
                            System.out.println(book);
                        }
                    }
                }
                case 4 -> {
                    int memberId = InputHelper.readInt(scanner, "Enter member ID: ");
                    int bookId = InputHelper.readInt(scanner, "Enter book ID: ");
                    String result = libraryService.borrowBook(memberId, bookId, LocalDate.now());
                    System.out.println(result);
                }
                case 5 -> {
                    int loanId = InputHelper.readInt(scanner, "Enter loan ID: ");
                    String result = libraryService.returnBook(loanId, LocalDate.now());
                    System.out.println(result);
                }
                case 6 -> {
                    loanDAO.getAllOpenLoans().forEach(System.out::println);
                }
                case 0 -> running = false;
                default -> System.out.println("Invalid option. Try again.");
            }
        }

        System.out.println("Program closed.");
        scanner.close();
    }

    private static void seedDemoData(BookDAO bookDAO, MemberDAO memberDAO) {
        if (bookDAO.getAllBooks().isEmpty()) {
            bookDAO.addBook("Java Basics", "James Green", "Programming");
            bookDAO.addBook("Database Systems", "Mina Patel", "Computing");
            bookDAO.addBook("Clean Code", "Robert Martin", "Programming");
        }
        if (memberDAO.getAllMembers().isEmpty()) {
            memberDAO.registerMember("John Smith", "john@example.com", "07123456789");
        }
    }
}
