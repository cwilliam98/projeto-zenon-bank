package br.com.zenon;

import br.com.zenon.fraud.*;

import java.math.BigDecimal;

public class ZenonFraudDetectorApplication {

    public static void main(String[] args) {
        var transactions = TransactionIngestor.ingestTransactions("data/PS_20174392719_1491204439457_log.csv");
        transactions
                .stream()
                .limit(10)
                .forEach(System.out::println);
    }
}
