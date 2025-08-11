package com.mycompany.trabalho_finalv2.model.vo;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Projectile {
    
    int x, y, width, height, localX, timeAlive;
    int speed; // Velocidade do projétil
    int direction; // Direção do projétil (exemplo: 0 ou 1)
    Rectangle hitBox;
    boolean setted;
    Player player;
    
    public Projectile(int x, int y, int direction, int cameraX, Player player) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.width = 10; // Largura do projétil
        this.height = 10; // Altura do projétil
        this.speed = 5; // Velocidade do projétil
        
        this.player = player;
        
        this.localX = x + cameraX;
        
        hitBox = new Rectangle(x, y, width, height);
    }
    
    public void draw(Graphics2D gtd) {
        gtd.setColor(Color.blue);
        gtd.fillRect(x, y, width, height);
    }
    
    public void set() {
        x = localX;
        hitBox.x = x;
        setted = true;
    }
    
    public void move() {
        if (direction == 0) {
            x -= speed + player.xspeed; // Movimento para a esquerda
        } else {
            x += speed + player.xspeed; // Movimento para a direita
        }
        
        hitBox.x = x;
    }
    
    public int getX() {
        return x;
    }
}