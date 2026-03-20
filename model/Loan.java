package model;

import java.time.LocalDate;

public class Loan {
    private int loanId;
    private int memberId;
    private int bookId;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public Loan(int loanId, int memberId, int bookId, LocalDate loanDate, LocalDate dueDate, LocalDate returnDate) {
        this.loanId = loanId;
        this.memberId = memberId;
        this.bookId = bookId;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
    }

    public int getLoanId() { return loanId; }
    public int getMemberId() { return memberId; }
    public int getBookId() { return bookId; }
    public LocalDate getLoanDate() { return loanDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }

    public boolean isReturned() {
        return returnDate != null;
    }

    public boolean isOverdue(LocalDate today) {
        return !isReturned() && today.isAfter(dueDate);
    }

    public void closeLoan(LocalDate dateReturned) {
        this.returnDate = dateReturned;
    }

    @Override
    public String toString() {
        return "Loan{id=" + loanId + ", memberId=" + memberId + ", bookId=" + bookId +
                ", loanDate=" + loanDate + ", dueDate=" + dueDate + ", returnDate=" + returnDate + "}";
    }
}
