/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.trabalho_finalv2.model.vo;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

/**
 *
 * @author Matheus Lourenço
 */
public class Enemy {
    
    int x, y, width, height, startX, direction;
    GamePanel panel;
    
    Player player;
    
    Rectangle hitBox;
    
    Timer gameTimer;
    
    ArrayList<Projectile> projectiles;
    private Timer projectileTimer;
    
    public Enemy(int x, int y, int width, int height, int direction, GamePanel panel, Player player) {
        this.x = x;
        this.y = y;
        startX = x;
        this.width = width;
        this.height = height;
        this.direction = direction;
        this.panel = panel;
        
        this.player = player;
        
        hitBox = new Rectangle(x, y, width, height);
        projectiles = new ArrayList<>();
        
        projectileTimer = new Timer();
        projectileTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                launchProjectile(panel.cameraX);
            }
        }, 0, 3000);
    }
    
    public void draw(Graphics2D gtd) {
        gtd.setColor(Color.red);
        gtd.fillRect(x, y, width, height);
        
        for (Projectile projectile : projectiles) {
            projectile.draw(gtd);
        }
    }
    
    public void set(int cameraX) {
        x = startX + cameraX;
        hitBox.x = x;
        
    }
    
    public void moveProjectile(int cameraX) {
        for (int i = 0; i < projectiles.size(); i++) {
            Projectile p = projectiles.get(i);
            p.move();
            if(p.timeAlive > 100) {
                projectiles.remove(p);
            }
        }
        gameTimer = new Timer();
            gameTimer.schedule(new TimerTask() {
            
                @Override
                public void run() {
                    for (int i = 0; i < projectiles.size(); i++) {
                        Projectile p = projectiles.get(i);
                        p.timeAlive++;
                    }
                }
                
        }, 0, 100000);
        
    }
    
    private void launchProjectile(int cameraX) {
        x = startX + cameraX;
        if(direction == 0){
            int startX = x; // Começa o projétil na metade da largura do inimigo
        }
        int startY = y + height/2;    // Começa o projétil na parte inferior do inimigo
        
        Projectile projectile = new Projectile(startX, startY, direction, panel.cameraX, player);
        projectiles.add(projectile);
    }
}