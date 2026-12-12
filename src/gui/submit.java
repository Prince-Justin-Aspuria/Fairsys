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

public class submit extends JButton{
    private Image normal;
    
    public submit(){
        java.net.URL url = getClass().getResource(
            "/gui/images/Submitbutton.png"
        );

        if (url == null) {
            throw new IllegalArgumentException(
                "Cannot find Submitbutton.png"
            );
        }
        
        normal = new ImageIcon(url).getImage();

        setBorderPainted(false);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setOpaque(false);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (normal != null) {
            g.drawImage(
                normal,
                0, 0,
                getWidth(), getHeight(),
                this
            );
        }
    }
}
