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

public class bgfromto extends JPanel{
    private Image normal;
    public bgfromto(){
        java.net.URL url = getClass().getResource(
            "/gui/images/fromtobar.png"
        );

        if (url == null) {
            throw new IllegalArgumentException(
                "Cannot find fromtobar.png"
            );
        }
        
        normal = new ImageIcon(url).getImage();

        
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
