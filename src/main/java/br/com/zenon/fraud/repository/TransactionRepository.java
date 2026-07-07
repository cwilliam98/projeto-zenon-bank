package br.com.zenon.fraud.repository;

import br.com.zenon.fraud.domain.Transaction;

import java.util.Optional;

public interface TransactionRepository {
    Optional<Transaction> getTransactionByCustomerName(String name);

    void save(Transaction transaction);
}
