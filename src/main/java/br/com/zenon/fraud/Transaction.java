package br.com.zenon.fraud;

import java.math.BigDecimal;

public record Transaction(
        Long step,
        TransactionType type,
        BigDecimal amount,
        CustomerOrigem customerOrigem,
        CustomerDestination customerDestination,
        boolean isFraud,
        boolean isFlaggedFraud) {
}
