/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.trabalho_finalv2.model.vo;

import com.mycompany.trabalho_finalv2.util.WallManager;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.JPanel;

/**
 *
 * @author Matheus Lourenço
 */
public class GamePanel extends JPanel implements ActionListener{

    Player player;
    ArrayList<Wall> walls = new ArrayList<>();
    WallManager manager = new WallManager();
    ArrayList<Enemy> enemies = new ArrayList<>();
    
    int cameraX, offset;
    
    Timer gameTimer;
    
    public GamePanel() {
        
        player = new Player(400, 200, this);
            
        reset();
        
        gameTimer = new Timer();
        gameTimer.schedule(new TimerTask() {
            
            @Override
            public void run() {
                
                
                player.set();
                for(Wall wall:walls) wall.set(cameraX);
                
                
                repaint();
            }
            
            
        }, 0, 17);
    }
    
    public void reset() {
        player.x = 200;
        player.y = 150;
        cameraX = 150;
        player.xspeed = 0;
        player.yspeed = 0;
        walls.clear();
        for(Enemy enemy: enemies) enemy.projectiles.clear();
        enemies.clear();
        offset = -150;
        makeWalls(offset);
    }
    
    public void makeWalls(int offset) {
        int s = 50;
        int index = 0;
        
        switch (index) {
            case 0:
                walls = (ArrayList<Wall>) manager.wallRn.listarWalls();
                break;
            case 1:
                
                break;
            default:
                break;
        }
    }
    
    public void paint(Graphics g) {
        
        super.paint(g);
        
        Graphics2D gtd = (Graphics2D) g;
        
        player.draw(gtd);
        for(Wall wall: walls) wall.draw(gtd);
        for(Enemy enemy:enemies) enemy.draw(gtd);
    }
    

    public void KeyPressed(KeyEvent e) {
        if(e.getKeyChar() == 'a') player.keyLeft = true;
        if(e.getKeyChar() == 'd') player.keyRight = true;
        if(e.getKeyChar() == 'w') player.keyUp = true;
        if(e.getKeyChar() == 's') player.keyDown = true;
        if(e.getKeyChar() == 'r') player.keyReset = true;
    }

    public void KeyReleased(KeyEvent e) {
        if(e.getKeyChar() == 'a') player.keyLeft = false;
        if(e.getKeyChar() == 'd') player.keyRight = false;
        if(e.getKeyChar() == 'w') player.keyUp = false;
        if(e.getKeyChar() == 's') player.keyDown = false;
        if(e.getKeyChar() == 'r') player.keyReset = false;
    }
    
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}