package model;

public class Fine {
    private int fineId;
    private int loanId;
    private double amount;
    private boolean paid;

    public Fine(int fineId, int loanId, double amount, boolean paid) {
        this.fineId = fineId;
        this.loanId = loanId;
        this.amount = amount;
        this.paid = paid;
    }

    public int getFineId() { return fineId; }
    public int getLoanId() { return loanId; }
    public double getAmount() { return amount; }
    public boolean isPaid() { return paid; }

    public void markPaid() {
        this.paid = true;
    }

    public static double calculate(int daysLate) {
        return Math.max(0, daysLate) * 0.50;
    }
}
