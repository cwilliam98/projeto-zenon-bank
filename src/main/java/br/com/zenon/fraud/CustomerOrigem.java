package br.com.zenon.fraud;

import java.math.BigDecimal;

public record CustomerOrigem(
        String nameOrig,
        BigDecimal oldbalanceOrg,
        BigDecimal newbalanceOrig) {
}
