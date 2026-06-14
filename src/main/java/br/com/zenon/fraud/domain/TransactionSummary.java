package br.com.zenon.fraud.domain;

import java.math.BigDecimal;

public class TransactionSummary {

    public Long totalTransactions;
    public BigDecimal totalAmount;
    public Long totalFrauds;

    public TransactionSummary() {
        this.totalTransactions = 0L;
        this.totalAmount = BigDecimal.ZERO;
        this.totalFrauds = 0L;
    }

    @Override
    public String toString() {
        return "Total Transactions: " + totalTransactions +
                "\nTotal Amount: " + totalAmount +
                "\nTotal Frauds: " + totalFrauds;
    }
}
