package br.com.zenon.fraud.utils;

import br.com.zenon.fraud.domain.CustomerDestination;
import br.com.zenon.fraud.domain.CustomerOrigem;
import br.com.zenon.fraud.domain.Transaction;
import br.com.zenon.fraud.domain.TransactionType;

import java.math.BigDecimal;

public class IngestorUtil {

    public static Transaction buildTransaction(String[] fields) {
        var customerOrigem = new CustomerOrigem(
                fields[3],
                new BigDecimal(fields[4]),
                new BigDecimal(fields[5])
        );
        var customerDestino = new CustomerDestination(
                fields[6],
                new BigDecimal(fields[7]),
                new BigDecimal(fields[8])
        );
        return new Transaction(
                Long.parseLong(fields[0]),
                TransactionType.valueOf(fields[1]),
                new BigDecimal(fields[2]),
                customerOrigem,
                customerDestino,
                Integer.parseInt(fields[9]) == 1,
                Integer.parseInt(fields[9]) == 1
        );
    }
}
