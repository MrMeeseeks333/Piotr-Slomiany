package dao;

import model.Loan;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LoanDAO {
    private final List<Loan> loans = new ArrayList<>();
    private int nextId = 1;

    public Loan createLoan(int memberId, int bookId, LocalDate loanDate, LocalDate dueDate) {
        Loan loan = new Loan(nextId++, memberId, bookId, loanDate, dueDate, null);
        loans.add(loan);
        return loan;
    }

    public Loan findById(int loanId) {
        return loans.stream()
                .filter(loan -> loan.getLoanId() == loanId)
                .findFirst()
                .orElse(null);
    }

    public List<Loan> getAllOpenLoans() {
        return loans.stream()
                .filter(loan -> !loan.isReturned())
                .collect(Collectors.toList());
    }
}
