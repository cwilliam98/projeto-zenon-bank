package br.com.zenon.fraud.repository;

import br.com.zenon.fraud.domain.CustomerDestination;
import br.com.zenon.fraud.domain.CustomerOrigem;
import br.com.zenon.fraud.domain.Transaction;
import br.com.zenon.fraud.domain.TransactionType;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.*;
import java.util.List;
import java.util.Optional;

public class TransactionSQLRepository implements TransactionRepository {

    public static final String INSERT_QUERY = """
            INSERT INTO transactions (
                step,
                type,
                amount,
                name_orig,
                old_balance_org,
                new_balance_orig,
                name_dest,
                old_balance_dest,
                new_balance_dest,
                is_fraud,
                is_flagged_fraud
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;
    private static final String URL = "jdbc:mysql://localhost:3306/zenon_bank?rewriteBatchedStatements=true";
    private static final String USER = "zenon";
    private static final String PASSWORD = "zenon123";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void createTable()
            throws IOException, SQLException {

        InputStream is = getClass().getClassLoader().getResourceAsStream("script.sql");
        String sql = new String(is.readAllBytes(), StandardCharsets.UTF_8);

        try (Connection connection = conectar();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.execute(sql);
        }
    }

    public TransactionSQLRepository() {
        try {
            createTable();
        } catch (SQLException | IOException e) {
            System.out.println("Erro ao criar a tabela");
        }
    }

    @Override
    public Optional<Transaction> getTransactionByCustomerName(String name) {
        String sql = "SELECT * FROM transactions WHERE name_orig = ?";

        try (Connection connection = conectar();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, name);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                CustomerOrigem origem = new CustomerOrigem(
                        rs.getString("name_orig"),
                        rs.getBigDecimal("old_balance_org"),
                        rs.getBigDecimal("new_balance_orig")
                );

                CustomerDestination destino = new CustomerDestination(
                        rs.getString("name_dest"),
                        rs.getBigDecimal("old_balance_dest"),
                        rs.getBigDecimal("new_balance_dest")
                );

                Transaction transaction = new Transaction(
                        rs.getLong("step"),
                        TransactionType.valueOf(rs.getString("type")),
                        rs.getBigDecimal("amount"),
                        origem,
                        destino,
                        rs.getBoolean("is_fraud"),
                        rs.getBoolean("is_flagged_fraud")
                );

                return Optional.of(transaction);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public void save(Transaction transaction) {

        try (Connection connection = conectar();
             PreparedStatement stmt = connection.prepareStatement(INSERT_QUERY)) {

            buildStatement(transaction, stmt);

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void saveAll(List<Transaction> transactions) {

        try (Connection connection = conectar()) {
            connection.setAutoCommit(false);
            try (PreparedStatement stmt = connection.prepareStatement(INSERT_QUERY)) {
                for (Transaction transaction : transactions) {
                    buildStatement(transaction, stmt);
                    stmt.addBatch();
                }
                stmt.executeBatch();
                connection.commit();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void buildStatement(Transaction transaction, PreparedStatement stmt) throws SQLException {
        stmt.setLong(1, transaction.step());
        stmt.setString(2, transaction.type().name());
        stmt.setBigDecimal(3, transaction.amount());

        stmt.setString(4, transaction.customerOrigem().nameOrig());
        stmt.setBigDecimal(5, transaction.customerOrigem().oldbalanceOrg());
        stmt.setBigDecimal(6, transaction.customerOrigem().newbalanceOrig());

        stmt.setString(7, transaction.customerDestination().nameDest());
        stmt.setBigDecimal(8, transaction.customerDestination().oldbalanceDest());
        stmt.setBigDecimal(9, transaction.customerDestination().newbalanceDest());

        stmt.setBoolean(10, transaction.isFraud());
        stmt.setBoolean(11, transaction.isFlaggedFraud());
    }

    public void deleteAll() {
        String sql = """
                DELETE FROM transactions;
                """;
        try (Connection connection = conectar();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
