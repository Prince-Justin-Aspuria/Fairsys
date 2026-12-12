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

public class settings extends JButton{
    private Image pressed;
    
    
    public settings(){
        java.net.URL url = getClass().getResource(
            "/gui/images/setting.png"
        );
        if (url == null) {
            throw new IllegalArgumentException(
                "Cannot find history.png"
            );
        }
        
        pressed = new ImageIcon(url).getImage();

        setBorderPainted(false);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setOpaque(false);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (pressed != null) {
            g.drawImage(
                pressed,
                0, 0,
                getWidth(), getHeight(),
                this
            );
        }
    }
}
