package br.com.zenon;

import br.com.zenon.fraud.*;

import java.math.BigDecimal;

public class ZenonFraudDetectorApplication {

    public static void main(String[] args) {
        var transactions = TransactionIngestor.ingestTransactions("data/paysim_with_bad_data.csv");
        transactions
                .stream()
                .limit(10)
                .forEach(System.out::println);
    }
}
