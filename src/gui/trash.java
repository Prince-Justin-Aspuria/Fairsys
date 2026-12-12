/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.*;
import javax.swing.*;

/**
 *
 * @author justi
 */
public class trash extends JButton{
    private Image normal;
    public trash(){
        java.net.URL url = getClass().getResource(
            "/gui/images/GarbageIcon.png"
        );

        if (url == null) {
            throw new IllegalArgumentException(
                "Cannot find history.png"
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
