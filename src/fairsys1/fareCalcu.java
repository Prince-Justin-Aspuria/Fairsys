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
    private static int minimumfare = 5;
    private static int additionalrate = 1;

    public fareCalcu() {
        fareHistoryDAO fareDAO = new fareHistoryDAO();
        int[] rates = fareDAO.getFareRates();

        if (rates != null) {
            defaultfare = rates[0];
            minimumfare = rates[1];
            additionalrate = rates[2];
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
    public static int getminfare() {
        return minimumfare;
    }
    public static int getadditionalrate() {
        return additionalrate;
    }
    public static void setdefaultfare(int value) {
        defaultfare = value;
    }
    public static void setminfare(int value) {
        minimumfare = value;
    }
    public static void setadditionalrate(int value) {
        additionalrate = value;
    }
}
