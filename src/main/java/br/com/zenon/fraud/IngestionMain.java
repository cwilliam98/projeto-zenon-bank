package br.com.zenon.fraud;

import br.com.zenon.fraud.repository.TransactionSQLRepository;
import br.com.zenon.fraud.service.EfficientTransactionIngestor;

public class IngestionMain {

    static void main() {
        var repository = new TransactionSQLRepository();
        var ingestor = new EfficientTransactionIngestor();

//        long startTime = System.currentTimeMillis();
//        ingestor.readAsStream("data/PS_20174392719_1491204439457_log.csv", repository::save);
//        long endTime = System.currentTimeMillis();
//        System.out.println("Time for insert 10000 transaction in db: " + (endTime - startTime) / 1000 + " s");

        long startTimeBatch = System.nanoTime();
        ingestor.readAsBatch("data/PS_20174392719_1491204439457_log.csv", (transactions) -> {
            System.out.printf(
                    "[%s] Gravando lote de %d registros%n",
                    Thread.currentThread().getName(),
                    transactions.size()
            );
            repository.saveAll(transactions);
        });
        long endTimeBatch = System.nanoTime();
        System.out.println("Time for insert all transaction in db with batch: " + (endTimeBatch - startTimeBatch) / 1_000_000_000.0 + " s");


    }
}
