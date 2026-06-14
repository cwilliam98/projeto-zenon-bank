package br.com.zenon.fraud.repository;

import br.com.zenon.fraud.domain.Transaction;
import br.com.zenon.fraud.service.TransactionIngestor;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class TransactionListRepository implements TransactionRepository {

    private final List<Transaction> transactions;

    public TransactionListRepository(List<Transaction> transactions) {
        Objects.requireNonNull(transactions);
        this.transactions = transactions;
    }

    public Optional<Transaction> getTransactionByCustomerName(String name) {
        return transactions.stream()
                .filter(t -> t.customerOrigem().nameOrig().equals(name))
                .findFirst();
    }
}
