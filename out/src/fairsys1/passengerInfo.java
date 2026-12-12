/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fairsys1;

/**
 *
 * @author justi
 */
public class passengerInfo {
    private String name;
    private int id;
    private int from;
    private int to;
    
    public passengerInfo(String name, int id, int from, int to){
        this.name = name;
        this.id = id;
        if (from < 1 || from > 8 || to < 1 || to > 8) {
            throw new IllegalArgumentException("Invalid location number.");
        }
        this.from = from;
        this.to = to;
    }
}

