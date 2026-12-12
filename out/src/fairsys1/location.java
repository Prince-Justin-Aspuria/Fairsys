/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fairsys1;

/**
 *
 * @author justi
 */
public class location {
    
    private String name;
    private int locnum;
    private double pos;

    public location(String name, int locnum, double pos) {
        this.name = name;
        this.locnum = locnum;
        this.pos = pos;
    } 
    public double getpos(){
        return pos;
    }
    public String getname(){
        return name;
    }
    public int getlocnum(){
        return locnum;
    }
}
