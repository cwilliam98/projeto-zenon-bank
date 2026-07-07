package br.com.zenon.fraud;

import br.com.zenon.fraud.repository.TransactionSQLRepository;
import br.com.zenon.fraud.service.TransactionIngestor;

public class DBMain {
    static void main() {
        var transactionsList = TransactionIngestor.ingestTransactions("data/PS_20174392719_1491204439457_log.csv");
        var repository = new TransactionSQLRepository();

        long startTime = System.currentTimeMillis();
        transactionsList.forEach(repository::save);
        long endTime = System.currentTimeMillis();
        System.out.println("Time for insert 10000 transaction in db: " + (endTime - startTime) / 1000 + " s");

        var existingCustomer = repository.getTransactionByCustomerName("C1231006815");
        System.out.println(existingCustomer);

        var nonExistingCustomer = repository.getTransactionByCustomerName("C12345");
        System.out.println(nonExistingCustomer);


        repository.deleteAll();
    }
}
