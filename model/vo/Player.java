/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.trabalho_finalv2.model.vo;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;


/**
 *
 * @author Matheus Lourenço
 */
public class Player{

    private Long primary_key;
    
    int health;
    
    GamePanel panel;
    int x, y, width, height;
    
    double xspeed, yspeed;
    
    Rectangle hitBox;
    
    boolean keyLeft, keyRight, keyUp, keyDown, keyReset;

    
    public Player(int x, int y, GamePanel panel) {
        
        this.panel = panel;
        this.x = x;
        this.y = y;
        
        width = 50;
        height = 100;
        hitBox = new Rectangle(x, y, width, height);
    }
    
    public void set() {
        
        if(keyLeft && keyRight || !keyLeft && !keyRight) xspeed *= 0.8;
        else if(keyLeft && !keyRight) xspeed--;
        else if(keyRight && !keyLeft) xspeed++;
        
        if(xspeed > 0 && xspeed < 1) xspeed = 0;
        if(xspeed < 0 && xspeed > -1) xspeed = 0;
        
        if(xspeed > 7) xspeed = 7;
        if(xspeed < -7) xspeed = -7;
        
        if(keyUp) {
            
            hitBox.y++;
            for(Wall wall: panel.walls) {
                if(wall.hitBox.intersects(hitBox)) yspeed = -11;
            }
            hitBox.y--;
            
        }
        yspeed += 0.5;
        
        hitBox.x += xspeed;
        for(Wall wall: panel.walls) {
            if(hitBox.intersects(wall.hitBox)) {
                hitBox.x -= xspeed;
                while(!wall.hitBox.intersects(hitBox)) hitBox.x += Math.signum(xspeed);
                hitBox.x -= Math.signum(xspeed);
                panel.cameraX += x - hitBox.x;
                xspeed = 0;
                hitBox.x = x;
            }
        }
        hitBox.y += yspeed;
        for(Wall wall: panel.walls) {
            if(hitBox.intersects(wall.hitBox)) {
                hitBox.y -= yspeed;
                while(!wall.hitBox.intersects(hitBox)) hitBox.y += Math.signum(yspeed);
                hitBox.y -= Math.signum(yspeed);
                yspeed = 0;
                y = hitBox.y;
            }
        }
        
        hitBox.x += xspeed;
        for(Enemy enemy: panel.enemies) {
            if(hitBox.intersects(enemy.hitBox)) {
                hitBox.x -= xspeed;
                while(!enemy.hitBox.intersects(hitBox)) hitBox.x += Math.signum(xspeed);
                hitBox.x -= Math.signum(xspeed);
                panel.cameraX += x - hitBox.x;
                xspeed = 0;
                hitBox.x = x;
            }
        }
        hitBox.y += yspeed;
        for(Enemy enemy: panel.enemies) {
            if(hitBox.intersects(enemy.hitBox)) {
                hitBox.y -= yspeed;
                while(!enemy.hitBox.intersects(hitBox)) hitBox.y += Math.signum(yspeed);
                hitBox.y -= Math.signum(yspeed);
                yspeed = 0;
                y = hitBox.y;
            }
        }
        
        panel.cameraX -= xspeed;
        y += yspeed;
        
        hitBox.x = x;
        hitBox.y = y;
        
        if(y > 800) panel.reset();
        if(keyReset) panel.reset();
    }
    
    public void draw(Graphics2D gtd) {
        gtd.setColor(Color.BLACK);
        gtd.fillRect(x, y, width, height);
        
    }
    
    public int getHealth() {
        return health;
    }

    public void setHealth(int life) {
        this.health = life;
    }
    
}