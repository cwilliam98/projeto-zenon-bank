package br.com.zenon.fraud.domain;

import br.com.zenon.fraud.utils.ValidationUtil;

import java.math.BigDecimal;

public record Transaction(
        Long step,
        TransactionType type,
        BigDecimal amount,
        CustomerOrigem customerOrigem,
        CustomerDestination customerDestination,
        boolean isFraud,
        boolean isFlaggedFraud) {

    public Transaction {
        ValidationUtil.validateNotNull(step, "step");
        ValidationUtil.validateNotNull(type, "type");
        ValidationUtil.validateNotNull(amount, "amount");

        if (step < 0) {
            throw new IllegalArgumentException("step could be positive: " + step);
        }

        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("amount could not be negative: " + amount);
        }

        ValidationUtil.validateNotNull(customerOrigem, "customerOrigem");
        ValidationUtil.validateNotNull(customerDestination, "customerDestination");

    }

    public Transaction(String line) {
        var lineSplit = line.split(",");
        this(
                Long.parseLong(lineSplit[0]),
                TransactionType.valueOf(lineSplit[1].toUpperCase()),
                new BigDecimal(lineSplit[2]),
                new CustomerOrigem(lineSplit[3], new BigDecimal(lineSplit[4]), new BigDecimal(lineSplit[5])),
                new CustomerDestination(lineSplit[6], new BigDecimal(lineSplit[7]), new BigDecimal(lineSplit[8])),
                Integer.parseInt(lineSplit[9]) == 1,
                Integer.parseInt(lineSplit[9]) == 1
        );
    }
}
