package service;

import dao.BookDAO;
import dao.LoanDAO;
import dao.MemberDAO;
import model.Book;
import model.Loan;
import model.Member;

import java.time.LocalDate;

public class LibraryService {
    private final BookDAO bookDAO;
    private final MemberDAO memberDAO;
    private final LoanDAO loanDAO;

    public LibraryService(BookDAO bookDAO, MemberDAO memberDAO, LoanDAO loanDAO) {
        this.bookDAO = bookDAO;
        this.memberDAO = memberDAO;
        this.loanDAO = loanDAO;
    }

    public String borrowBook(int memberId, int bookId, LocalDate today) {
        Member member = memberDAO.findById(memberId);
        if (member == null) {
            return "Borrow failed: member not found.";
        }

        Book book = bookDAO.findById(bookId);
        if (book == null) {
            return "Borrow failed: book not found.";
        }

        if (!book.isAvailable()) {
            return "Borrow failed: book is already on loan.";
        }

        LocalDate dueDate = today.plusDays(14);
        Loan loan = loanDAO.createLoan(memberId, bookId, today, dueDate);
        book.markOnLoan();

        return "Borrow successful. Loan ID: " + loan.getLoanId() + ", due date: " + dueDate;
    }

    public String returnBook(int loanId, LocalDate today) {
        Loan loan = loanDAO.findById(loanId);
        if (loan == null) {
            return "Return failed: loan not found.";
        }

        if (loan.isReturned()) {
            return "Return failed: this loan is already closed.";
        }

        Book book = bookDAO.findById(loan.getBookId());
        loan.closeLoan(today);
        if (book != null) {
            book.markAvailable();
        }

        if (today.isAfter(loan.getDueDate())) {
            return "Return successful. Book was overdue.";
        }

        return "Return successful.";
    }
}
