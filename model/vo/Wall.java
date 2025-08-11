/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.trabalho_finalv2.model.vo;

import com.mycompany.trabalho_finalv2.model.rn.WallRN;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.io.Serializable;
import javax.persistence.*;

/**
 *
 * @author Matheus Lourenço
 */
@Entity
@Table(
name = "Tb_Wall"
)
public class Wall implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    
    @Column(name = "terrain")
    int terrain;
    
    @Transient
    int x, y, width, height, startX;
    
    @Transient
    Rectangle hitBox;
    
    public Wall(int terrain, int x, int y, int width, int height) {
        this.terrain = terrain;
        this.x = x;
        this.y = y;
        startX = x;
        this.width = width;
        this.height = height;
        
        hitBox = new Rectangle(x, y, width, height);
    }
    
    public void draw(Graphics2D gtd) {
        gtd.setColor(Color.black);
        gtd.drawRect(x, y, width, height);
        gtd.setColor(Color.white);
        gtd.fillRect(x+1, y+1, width-2, height-2);
    }
    
    public int set(int cameraX) {
        x = startX + cameraX;
        hitBox.x = x;
        
        return x;
    }
}
