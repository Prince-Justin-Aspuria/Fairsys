/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fairsys1;

/**
 *
 * @author justi
 */
public class locmanager {
    private location[] locations;

    public locmanager() {
        locations = new location[8];
        locations[0] = new location("Imus", 1, 0);
        locations[1] = new location("Bacoor", 2, 8);
        locations[2] = new location("Kawit", 3, 24);
        locations[3] = new location("Noveleta", 4, 26);
        locations[4] = new location("Rosario", 5, 29);
        locations[5] = new location("General Trias", 6, 35);
        locations[6] = new location("Tanza", 7, 44);
        locations[7] = new location("Naic", 8, 58.4);
    }
    
    public location[] getLocStrings(){
        return locations;
    }
    
    public double getDistance(int from, int to) {
        if (from < 1 || from > 8 || to < 1 || to > 8) {
            throw new IllegalArgumentException("Invalid location number.");
        }
        double start = locations[from - 1].getpos();
        double end = locations[to - 1].getpos();
        return Math.abs(end - start);
    }
}
