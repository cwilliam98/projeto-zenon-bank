package br.com.zenon;

import br.com.zenon.fraud.service.FraudAnalyzer;
import br.com.zenon.fraud.service.TransactionIngestor;

public class ZenonFraudDetectorApplication {

    public static void main(String[] args) {
        var transactions = TransactionIngestor.ingestTransactions("data/PS_20174392719_1491204439457_log.csv");
        var totalFraud = FraudAnalyzer.getFraudTransactions(transactions);
        var top3Fraud = FraudAnalyzer.getTop3FraudTransactions(transactions);
        var top5CustomersWithMostFraud = FraudAnalyzer.getTop5CustomersWithMostFraud(transactions);
        var totalAmountOfFraud = FraudAnalyzer.getTotalAmountOfFraudTransactions(transactions);
        var fraudCountByTransactionType = FraudAnalyzer.getFraudCountByTransactionType(transactions);

            System.out.println("1. Total de transações fraudulentas: " + totalFraud.size());
            System.out.println("2. Top 3 transações fraudulentas: " + top3Fraud);
            System.out.println("3. Top 5 clientes com mais fraudes: " + top5CustomersWithMostFraud);
            System.out.println("4. Valor total das transações fraudulentas: " + totalAmountOfFraud);
            System.out.println("5. Contagem de fraudes por tipo de transação: " + fraudCountByTransactionType);
    }
}
