package br.com.zenon.fraud;

import br.com.zenon.fraud.service.TransactionReport;

public class ReportMain {

    static void main(String[] args) {
        TransactionReport report = new TransactionReport("data/PS_20174392719_1491204439457_log.csv");
        System.out.println(report.ingestTransactions());
    }
}
