package br.com.zenon.fraud.repository;

import br.com.zenon.fraud.domain.Transaction;
import br.com.zenon.fraud.service.TransactionIngestor;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class TransactionMapRepository implements TransactionRepository {
    private final Map<String, Transaction> transactions;

    public TransactionMapRepository(Map<String, Transaction> transactions) {
        this.transactions = transactions;
    }

    public Optional<Transaction> getTransactionByCustomerName(String name) {
        return Optional.ofNullable(transactions.get(name));
    }
}
