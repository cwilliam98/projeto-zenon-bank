package br.com.zenon;

import br.com.zenon.fraud.CustomerDestination;
import br.com.zenon.fraud.CustomerOrigem;
import br.com.zenon.fraud.Transaction;
import br.com.zenon.fraud.TransactionType;

import java.math.BigDecimal;

public class ZenonFraudDetectorApplication {

    public static void main(String[] args) {
        var customerOrigem = new CustomerOrigem(
                "C1231006815",
                new BigDecimal("170136.0"),
                new BigDecimal("160296.36"));
        var customerDestino = new CustomerDestination(
                "M1979787155",
                new BigDecimal("0.00"),
                new BigDecimal("0.00"));

        var firstTransaction = new Transaction(
                1L,
                TransactionType.PAYMENT,
                new BigDecimal("9839.64"),
                customerOrigem,
                customerDestino,
                false,
                false);

        var secondCustomerOrigem = new CustomerOrigem(
                "C1280323807",
                new BigDecimal("850002.52"),
                new BigDecimal("0.0"));
        var secondCustomerDestino = new CustomerDestination(
                "C873221189",
                new BigDecimal("6510099.11"),
                new BigDecimal("7360101.63"));

        var secondTransaction = new Transaction(
                743L,
                TransactionType.CASH_OUT,
                new BigDecimal("850002.52"),
                secondCustomerOrigem,
                secondCustomerDestino,
                false,
                false);

        System.out.println("First Transaction " + firstTransaction);
        System.out.println("Second Transaction " + secondTransaction);
    }
}
