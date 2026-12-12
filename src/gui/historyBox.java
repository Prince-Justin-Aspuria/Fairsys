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

public class historyBox extends JPanel{
    private Image bgimage;
    public historyBox(){
        bgimage = new ImageIcon(
            getClass().getResource("/gui/images/formbg.png")
        ).getImage();

        setOpaque(false);
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (bgimage!=null){
            g.drawImage(bgimage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
