/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.trabalho_finalv2;

import com.mycompany.trabalho_finalv2.model.vo.MainFrame;
import java.awt.Dimension;
import java.awt.Toolkit;
import static javax.swing.JFrame.EXIT_ON_CLOSE;


/**
 *
 * @author Matheus Lourenço
 */
public class JogoPlataforma {
    
    public static void main(String[] args) {
        MainFrame frame = new MainFrame();

        frame.setSize(700, 700);
        
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        frame.setLocation((int)(screenSize.getWidth()/2 - frame.getSize().getWidth()), (int)(2*screenSize.getHeight()/2 - frame.getSize().getHeight()));
        
        frame.setResizable(false);
        frame.setTitle("Jogo Java");
        frame.setVisible(true);
        
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
