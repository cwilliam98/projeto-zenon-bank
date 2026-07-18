package br.com.zenon.fraud.service;

import br.com.zenon.fraud.domain.Transaction;
import br.com.zenon.fraud.utils.IngestorUtil;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Stream;

public class EfficientTransactionIngestor {

    private final static Logger LOGGER = Logger.getLogger(EfficientTransactionIngestor.class.getName());
    public static final int LINE_BATCH_SIZE = 10000;

    public void readAsStream(String filePath, Consumer<Transaction> transactionConsumer) {
        Path path = Path.of(filePath);
        String line;
        try (Stream<String> files = Files.lines(path).skip(1).limit(LINE_BATCH_SIZE)) {
            LOGGER.log(Level.INFO, "Starting to read transactions from file: {0}", filePath);
            var iterator = files.iterator();

            while (iterator.hasNext()) {
                line = iterator.next();
                try {
                    String[] fields = line.split(",");
                    if (fields.length == 11) {
                        transactionConsumer.accept(IngestorUtil.buildTransaction(fields));
                    }
                } catch (IllegalArgumentException e) {
                    System.err.println("Erro: " + line + " | " + e.getMessage());
                }
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error reading transactions file", e);
        }
        LOGGER.log(Level.INFO, "Finish to read transactions from file: {0}", filePath);

    }

    public void readAsBatch(String filePath, Consumer<List<Transaction>> transactionConsumer) {
        ExecutorService executorService = Executors.newFixedThreadPool(16);
        try {
            var batchList = new ArrayList<Transaction>();
            Path path = Path.of(filePath);
            String line;
            try (Stream<String> files = Files.lines(path).skip(1)) {
                LOGGER.log(Level.INFO, "Starting to read transactions from file: {0}", filePath);
                var iterator = files.iterator();

                while (iterator.hasNext()) {
                    line = iterator.next();

                    try {
                        String[] fields = line.split(",");
                        if (fields.length == 11) {
                            batchList.add(IngestorUtil.buildTransaction(fields));
                        }
                    } catch (IllegalArgumentException e) {
                        System.err.println("Erro: " + line + " | " + e.getMessage());
                    }
                    if (batchList.size() == LINE_BATCH_SIZE) {
                        List<Transaction> currentBatch = batchList;
                        batchList = new ArrayList<>();
                        executorService.execute(() -> {
                            transactionConsumer.accept(currentBatch);
                        });
                    }
                }
            } catch (IOException e) {
                LOGGER.log(Level.SEVERE, "Error reading transactions file", e);
            }
            LOGGER.log(Level.INFO, "Finish to read transactions from file: {0}", filePath);

            if (!batchList.isEmpty()) {
                List<Transaction> currentBatch = batchList;
                executorService.execute(() -> transactionConsumer.accept(currentBatch));
            }

        } finally {
            executorService.shutdown();
            try {
                executorService.awaitTermination(1, TimeUnit.HOURS);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
