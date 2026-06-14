package br.com.zenon;

import br.com.zenon.fraud.repository.TransactionListRepository;
import br.com.zenon.fraud.repository.TransactionMapRepository;
import br.com.zenon.fraud.service.TransactionIngestor;

public class ZenonFraudDetectorApplication {

    public static void main(String[] args) {
        var transactionsList = TransactionIngestor.ingestTransactions("data/PS_20174392719_1491204439457_log.csv");
        var repository = new TransactionListRepository(transactionsList);

        var transactionsMap = TransactionIngestor.ingestTransactionsMap("data/PS_20174392719_1491204439457_log.csv");
        var repositoryMap = new TransactionMapRepository(transactionsMap);

        repository.getTransactionByCustomerName("C1231006815")
                .ifPresentOrElse(System.out::println,
                        () -> System.out.println("Transaction not found for customer C1231006815"));
        repository.getTransactionByCustomerName("C12345")
                .ifPresentOrElse(System.out::println,
                        () -> System.out.println("Transaction not found for customer C12345"));

        long startTime = System.nanoTime();
        repository.getTransactionByCustomerName("C707662966")
                .ifPresentOrElse(System.out::println,
                        () -> System.out.println("Transaction not found for customer C707662966"));
        long endTime = System.nanoTime();

        System.out.println("Time for find transaction with List: " + (endTime - startTime) / 1_000_000.0 + " ms");

        long startTimeMap = System.nanoTime();
        repositoryMap.getTransactionByCustomerName("C707662966")
                .ifPresentOrElse(System.out::println,
                        () -> System.out.println("Transaction not found for customer C707662966"));
        long endTimeMap = System.nanoTime();

        System.out.println("Time for find transactio with map: " + (endTimeMap - startTimeMap) / 1_000_000.0 + " ms");

    }
}
