package br.com.zenon.fraud.service;

import br.com.zenon.fraud.domain.Transaction;
import br.com.zenon.fraud.domain.TransactionType;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class FraudAnalyzer {

    public static List<Transaction> getFraudTransactions(List<Transaction> transactions) {
        return transactions.stream()
                .filter(Transaction::isFraud)
                .toList();
    }

    public static List<String> getTop3FraudTransactions(List<Transaction> transactions) {
        return transactions.stream()
                .filter(Transaction::isFraud)
                .sorted((t1, t2) -> t2.amount().compareTo(t1.amount()))
                .limit(3)
                .map(Transaction::amount)
                .map(BigDecimal::toPlainString)
                .toList();
    }

    public static Set<String> getTop5CustomersWithMostFraud(List<Transaction> transactions) {
        return transactions.stream()
                .filter(Transaction::isFraud)
                .sorted((t1, t2) -> t2.amount().compareTo(t1.amount()))
                .limit(5)
                .map(t -> t.customerOrigem().nameOrig())
                .collect(Collectors.toSet());
    }

    public static BigDecimal getTotalAmountOfFraudTransactions(List<Transaction> transactions) {
        return transactions.stream()
                .filter(Transaction::isFraud)
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public static Map<TransactionType, Long> getFraudCountByTransactionType(List<Transaction> transactions) {
        return transactions.stream()
                .filter(Transaction::isFraud)
                .collect(Collectors.groupingBy(Transaction::type, Collectors.counting()));
    }


}
