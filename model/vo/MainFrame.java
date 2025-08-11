/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.trabalho_finalv2.model.vo;

import com.mycompany.trabalho_finalv2.util.KeyChecker;
import com.mycompany.trabalho_finalv2.util.WallManager;
import java.awt.Color;
import javax.swing.JFrame;


/**
 *
 * @author Matheus Lourenço
 */
public class MainFrame extends JFrame{

    public MainFrame() {
        GamePanel panel = new GamePanel();
        panel.setLocation(0,0);
        panel.setSize(this.getSize());
        panel.setBackground(Color.LIGHT_GRAY);
        panel.setVisible(true);
        this.add(panel);
        WallManager manager = new WallManager();
        manager.wallRn.inserirWall(manager.createWall());
        
        addKeyListener(new KeyChecker(panel));
    }
}