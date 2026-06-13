package br.com.zenon.fraud.domain;

import br.com.zenon.fraud.utils.ValidationUtil;

import java.math.BigDecimal;

public record CustomerOrigem(
        String nameOrig,
        BigDecimal oldbalanceOrg,
        BigDecimal newbalanceOrig) {

    public CustomerOrigem {
        ValidationUtil.validateNotNull(nameOrig, "nameOrig");
        ValidationUtil.validateNotNull(oldbalanceOrg, "oldbalanceOrg");
        ValidationUtil.validateNotNull(newbalanceOrig, "newbalanceOrig");

        if (oldbalanceOrg.compareTo(BigDecimal.ZERO) < 0 || newbalanceOrig.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("balance origem could not be negative: " + oldbalanceOrg + " " + newbalanceOrig);
        }

        if (nameOrig.isBlank()) {
            throw new IllegalArgumentException("nameOrig invalid: " + nameOrig);
        }
    }
}
