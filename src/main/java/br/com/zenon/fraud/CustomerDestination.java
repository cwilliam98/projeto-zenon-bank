package br.com.zenon.fraud;

import java.math.BigDecimal;

public record CustomerDestination(
        String nameDest,
        BigDecimal oldbalanceDest,
        BigDecimal newbalanceDest
) {
}
