/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

/**
 *
 * @author justi
 */
import javax.swing.*;
import java.awt.*;

public class history extends JButton{
    private Image pressed;
    private Image notpressed;
    private boolean selected = false;

    public history() {

        java.net.URL imgurl = getClass().getResource(
            "/gui/images/history.png"
        );
        
        java.net.URL not = getClass().getResource(
            "/gui/images/history1.png"
        );

        if (imgurl == null) {
            throw new IllegalArgumentException(
                "Cannot find history.png"
            );
        }
        if (not == null) {
            throw new IllegalArgumentException(
                "Cannot find history_not.png"
            );
        }

        pressed = new ImageIcon(imgurl).getImage();
        notpressed = new ImageIcon(not).getImage();
        
        setBorderPainted(false);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setOpaque(false);
    }
    
    public void setselected(boolean selected){
        this.selected = selected;
        repaint();
    }
    
    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);
        
        Image current = selected? pressed : notpressed;

        if (current != null) {
            g.drawImage(
                current,
                0, 0,
                getWidth(), getHeight(),
                this
            );
        }
    }
}
