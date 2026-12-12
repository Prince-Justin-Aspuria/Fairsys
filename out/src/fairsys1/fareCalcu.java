/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fairsys1;
import database.fareHistoryDAO;
/**
 *
 * @author justi
 */
public class fareCalcu {

    private static int defaultfare = 15;
    private static double minimumfare = 5;
    private static int additionalrate = 1;

    public fareCalcu() {
        loadRates();
    }

    // Loads the latest saved rates from the database into the static settings
    public static void loadRates() {
        fareHistoryDAO fareDAO = new fareHistoryDAO();
        double[] rates = fareDAO.getFareRates();

        if (rates != null) {
            defaultfare = (int) rates[0];
            minimumfare = rates[1];
            additionalrate = (int) rates[2];
        }
    }

    public int getfare(double distance) {
        if (distance < minimumfare) {
            return defaultfare;
        } else {
            return defaultfare
                    + (int) Math.ceil(distance - minimumfare) * additionalrate;
        }
    }

    public static int getdefaultfare() {
        return defaultfare;
    }
    public static double getminfare() {
        return minimumfare;
    }
    public static int getadditionalrate() {
        return additionalrate;
    }
    public static void setdefaultfare(int value) {
        defaultfare = value;
    }
    public static void setminfare(double value) {
        minimumfare = value;
    }
    public static void setadditionalrate(int value) {
        additionalrate = value;
    }
}
