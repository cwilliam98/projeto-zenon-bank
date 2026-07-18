package br.com.zenon.fraud.service;

import br.com.zenon.fraud.domain.CustomerDestination;
import br.com.zenon.fraud.domain.CustomerOrigem;
import br.com.zenon.fraud.domain.Transaction;
import br.com.zenon.fraud.domain.TransactionType;
import br.com.zenon.fraud.utils.IngestorUtil;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;


public class TransactionIngestor {

    private final static Logger LOGGER = Logger.getLogger(TransactionIngestor.class.getName());

    public static List<Transaction> ingestTransactions(String filePath) {
        List<Transaction> transactions = new ArrayList<>();
        String line;
        try (FileInputStream fs = new FileInputStream(filePath)) {
            Scanner sc = new Scanner(fs);
            LOGGER.log(Level.INFO, "Starting to read transactions from file: {0}", filePath);
            int count = 0;
            while (count < 10000) {
                line = sc.nextLine();
                count++;
                if (count == 1) continue;

                try {
                    String[] fields = line.split(",");
                    if (fields.length == 11) {
                        transactions.add(IngestorUtil.buildTransaction(fields));
                    }
                } catch (IllegalArgumentException e) {
                    System.err.println("Erro: " + line + " | " + e.getMessage());
                }
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error reading transactions file", e);
        }
        LOGGER.log(Level.INFO, "Finish to read transactions from file: {0}", filePath);
        return transactions;
    }

    public static Map<String, Transaction> ingestTransactionsMap(String filePath) {
        Map<String, Transaction> transactions = new HashMap<>();
        String line;
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            LOGGER.log(Level.INFO, "Starting to read transactions from file: {0}", filePath);
            int count = 0;
            br.readLine();
            while (count < 100000 && br.ready()) {
                line = br.readLine();
                try {
                    String[] fields = line.split(",");
                    if (fields.length == 11) {
                        var transaction = IngestorUtil.buildTransaction(fields);
                        transactions.put(transaction.customerOrigem().nameOrig(), transaction);
                    }
                    count++;
                } catch (IllegalArgumentException e) {
                    System.err.println("Erro: " + line + " | " + e.getMessage());
                }
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error reading transactions file", e);
        }
        return transactions;
    }

}
