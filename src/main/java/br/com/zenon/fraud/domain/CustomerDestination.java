package br.com.zenon.fraud.domain;

import br.com.zenon.fraud.utils.ValidationUtil;

import java.math.BigDecimal;

public record CustomerDestination(
        String nameDest,
        BigDecimal oldbalanceDest,
        BigDecimal newbalanceDest
) {
    public CustomerDestination {
        ValidationUtil.validateNotNull(nameDest, "nameDest");
        ValidationUtil.validateNotNull(oldbalanceDest, "oldbalanceDest");
        ValidationUtil.validateNotNull(newbalanceDest, "newbalanceDest");

        if (oldbalanceDest.compareTo(BigDecimal.ZERO) < 0 || newbalanceDest.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("balance destination could not be negative: " + oldbalanceDest + " " + newbalanceDest);
        }

        if (nameDest.isBlank()) {
            throw new IllegalArgumentException("nameDest invalid: " + nameDest);
        }
    }
}
