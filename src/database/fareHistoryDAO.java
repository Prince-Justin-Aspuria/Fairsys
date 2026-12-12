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
import java.util.ArrayList;
import java.util.List;
import model.FareRecord;

public class fareHistoryDAO {

    // SAVE A RECORD
    
    public boolean addRecords(List<FareRecord> records) {
        if (records == null || records.isEmpty()) {
            return false;
        }
        String sql = "INSERT INTO fare_history "
                    + "(passenger_name, pickup, dropoff, distance, fare, "
                    + "transaction_date, base_fare, minimum_distance, additional_rate) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = dbConnect.getConnection()) {

            conn.setAutoCommit(false);

            try {
                try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

                    for (FareRecord record : records) {

                        pstmt.setString(1, record.getPassengerName());
                        pstmt.setString(2, record.getPickup());
                        pstmt.setString(3, record.getDropoff());
                        pstmt.setDouble(4, record.getDistance());
                        pstmt.setInt(5, record.getFare());
                        pstmt.setString(6, record.getTransactionDate());
                        pstmt.setInt(7, record.getBaseFare());
                        pstmt.setDouble(8, record.getMinimumDistance());
                        pstmt.setInt(9, record.getAdditionalRate());

                        pstmt.executeUpdate();
                    }
                }

                conn.commit();
                return true;

            } catch (SQLException e) {

                conn.rollback();
                e.printStackTrace();
                return false;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // RETRIEVE ALL RECORDS
    public List<FareRecord> getAllRecords() {
        
        List<FareRecord> records = new ArrayList<>();
        String sql = "SELECT * FROM fare_history ORDER BY record_id DESC";

        try (Connection conn = dbConnect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                FareRecord record = new FareRecord(
                    rs.getInt("record_id"),
                    rs.getString("passenger_name"),
                    rs.getString("pickup"),
                    rs.getString("dropoff"),
                    rs.getDouble("distance"),
                    rs.getInt("fare"),
                    rs.getString("transaction_date"),
                    rs.getInt("base_fare"),
                    rs.getDouble("minimum_distance"),
                    rs.getInt("additional_rate")
                );

                records.add(record);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return records;
    }

    // DELETE A RECORD
    public boolean deleteRecord(int recordId) {

        String sql = "DELETE FROM fare_history WHERE record_id = ?";

        try (Connection conn = dbConnect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, recordId);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        
    }
    
    public int[] getFareRates() {

        String sql = "SELECT base_fare, minimum_distance, additional_rate "
                   + "FROM fare_rates ORDER BY rate_id DESC LIMIT 1";

        try (Connection conn = dbConnect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {
                return new int[] {
                    rs.getInt("base_fare"),
                    rs.getInt("minimum_distance"),
                    rs.getInt("additional_rate")
                };
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    public boolean saveFareRates(int baseFare, double minimumDistance, int additionalRate) {

        String sql = """
            INSERT INTO fare_rates (base_fare, minimum_distance, additional_rate)
            VALUES (?, ?, ?)
        """;

        try (Connection conn = dbConnect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, baseFare);
            pstmt.setDouble(2, minimumDistance);
            pstmt.setInt(3, additionalRate);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
}
