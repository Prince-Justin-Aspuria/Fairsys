/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

/**
 *
 * @author justi
 */


import java.sql.*;

public class dbInitializer {

    public static void initialize() {

        String createFareHistory = """
            CREATE TABLE IF NOT EXISTS fare_history (
                record_id INTEGER PRIMARY KEY AUTOINCREMENT,
                passenger_name TEXT NOT NULL,
                pickup TEXT NOT NULL,
                dropoff TEXT NOT NULL,
                distance REAL NOT NULL,
                fare INTEGER NOT NULL,
                transaction_date TEXT NOT NULL,
                base_fare INTEGER NOT NULL DEFAULT 15,
                minimum_distance REAL NOT NULL DEFAULT 5,
                additional_rate INTEGER NOT NULL DEFAULT 1
            );
        """;

        String createFareRates = """
            CREATE TABLE IF NOT EXISTS fare_rates (
                rate_id INTEGER PRIMARY KEY AUTOINCREMENT,
                base_fare INTEGER NOT NULL,
                minimum_distance REAL NOT NULL,
                additional_rate INTEGER NOT NULL
            );
        """;

        String insertDefaultRates = """
            INSERT INTO fare_rates (base_fare, minimum_distance, additional_rate)
            SELECT 15, 5, 1
            WHERE NOT EXISTS (SELECT 1 FROM fare_rates);
        """;

        try (Connection conn = dbConnect.getConnection();
             Statement stmt = conn.createStatement()) {

            // Create database tables
            stmt.execute(createFareHistory);
            stmt.execute(createFareRates);

            // Insert default fare settings if none exist
            stmt.execute(insertDefaultRates);

            // Update older databases if columns are missing
            addColumnIfMissing(conn, "base_fare", "INTEGER NOT NULL DEFAULT 15");
            addColumnIfMissing(conn, "minimum_distance", "REAL NOT NULL DEFAULT 5");
            addColumnIfMissing(conn, "additional_rate", "INTEGER NOT NULL DEFAULT 1");

            System.out.println("Database tables initialized!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void addColumnIfMissing(
            Connection conn, String columnName, String columnDefinition)
            throws SQLException {

        boolean exists = false;

        String checkColumn = "PRAGMA table_info(fare_history)";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(checkColumn)) {

            while (rs.next()) {
                if (columnName.equals(rs.getString("name"))) {
                    exists = true;
                    break;
                }
            }
        }

        if (!exists) {
            String sql = "ALTER TABLE fare_history ADD COLUMN "
                    + columnName + " " + columnDefinition;

            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate(sql);
            }
        }
    }
}
