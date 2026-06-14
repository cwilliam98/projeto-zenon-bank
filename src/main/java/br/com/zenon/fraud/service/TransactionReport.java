package br.com.zenon.fraud.service;

import br.com.zenon.fraud.domain.Transaction;
import br.com.zenon.fraud.domain.TransactionSummary;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class TransactionReport {

    private final String transactionFileName;

    public TransactionReport(String transactionFileName) {
        this.transactionFileName = transactionFileName;
    }

    public TransactionSummary ingestTransactions() {
        var path = Path.of(transactionFileName);
        try (Stream<String> files = Files.lines(path)) {
            TransactionSummary summary = new TransactionSummary();
            files.skip(1)
                    .map(Transaction::new)
                    .forEach(t -> {
                        summary.totalTransactions++;
                        summary.totalAmount = summary.totalAmount.add(t.amount());
                        summary.totalFrauds = t.isFraud() ? summary.totalFrauds + 1 : summary.totalFrauds;
                    });

            return summary;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
