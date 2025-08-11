/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.trabalho_finalv2.util;

import com.mycompany.trabalho_finalv2.model.rn.WallRN;
import com.mycompany.trabalho_finalv2.model.vo.Wall;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Matheus Lourenço
 */
public class WallManager {
    
    public WallRN wallRn = new WallRN();
    
    public List<Wall> createWall() {
        int s = 50;
        List<Wall> walls = new ArrayList<>();
        
        for(int i = 0; i < 14; i++) walls.add(new Wall(1,i * 50, 600, s, s));
        for(int i = 0; i < 5; i++) walls.add(new Wall(2,i*50 + 700, 600, s, s));
        walls.add(new Wall(2,500 + 700, 600, s, s));
        walls.add(new Wall(2,550 + 700, 600, s, s));
        walls.add(new Wall(2,600 + 700, 600, s, s));
        walls.add(new Wall(2,650 + 700, 600, s, s));
        walls.add(new Wall(2,700 + 700, 600, s, s));
        walls.add(new Wall(2,750 + 700, 600, s, s));
        for(int i = 0; i < 14; i++) walls.add(new Wall(3,i*50 + 1400, 600, s, s));
        for(int i = 0; i < 12; i++) walls.add(new Wall(3,i*50 + 50 + 1400, 550, s, s));
        for(int i = 0; i < 10; i++) walls.add(new Wall(3,i*50 + 100 + 1400, 500, s, s));
        for(int i = 0; i < 8; i++) walls.add(new Wall(3,i*50 + 150 + 1400, 450, s, s));
        for(int i = 0; i < 6; i++) walls.add(new Wall(3,i*50 + 200 + 1400, 400, s, s));
        for(int i = 0; i < 5; i++) walls.add(new Wall(4,i*50, 600 + 1400, s, s));
        for(int i = 0; i < 5; i++) walls.add(new Wall(4,i*50 + 450 + 1400, 600, s, s));
        walls.add(new Wall(4,150 + 2100, 550, s, s));
        walls.add(new Wall(4,200 + 2100, 550, s, s));
        walls.add(new Wall(4,200 + 2100, 500, s, s));
        walls.add(new Wall(4,200 + 2100, 450, s, s));
        walls.add(new Wall(4,500 + 2100, 550, s, s));
        walls.add(new Wall(4,450 + 2100, 550, s, s));
        walls.add(new Wall(4,450 + 2100, 500, s, s));
        walls.add(new Wall(4,450 + 2100, 450, s, s));
        for(int i = 0; i < 5; i++) walls.add(new Wall(5,i*50 + 2800, 600, s, s));
        for(int i = 0; i < 4; i++) walls.add(new Wall(5,i*50 + 50 + 2800, 550, s, s));
        for(int i = 0; i < 3; i++) walls.add(new Wall(5,i*50 + 100 + 2800, 500, s, s));
        for(int i = 0; i < 2; i++) walls.add(new Wall(5,i*50 + 150 + 2800, 450, s, s));
        for(int i = 0; i < 4; i++) walls.add(new Wall(5,i*50 + 500 + 2800, 600, s, s));
        for(int i = 0; i < 5; i++) walls.add(new Wall(6,i*50 + 3500, 600, s, s));
        for(int i = 0; i < 3; i++) walls.add(new Wall(6,i*50 + 100 + 3500, 550, s, s));
        for(int i = 0; i < 2; i++) walls.add(new Wall(6,i*50 + 150 + 3500, 500, s, s));
        for(int j = 0; j < 4; j++) {
            for(int i = 0; i < 4; i++) walls.add(new Wall(6,i*50 + 350 + 3500, 400 + j*50, s, s));
        }   
        for(int i = 0; i < 7; i++) walls.add(new Wall(6,i*50 + 350 + 3500, 600, s, s));
        for(int i = 0; i < 2; i++) walls.add(new Wall(6,550 + 3500, 500 + i * 50, s, s));
        for(int i = 0; i < 14; i++) walls.add(new Wall(7,i*50 + 4200, 600, s, s));
        for(int i = 0; i < 7; i++) walls.add(new Wall(7,i*50 + 200 + 4200, 450, s, s));
        walls.add(new Wall(8, 0 + 4900, 600, s, s));
        walls.add(new Wall(8,50 + 4900, 600, s, s));
        walls.add(new Wall(8,150 + 4900, 500, s, s));
        walls.add(new Wall(8,200 + 4900, 500, s, s));
        walls.add(new Wall(8,300 + 4900, 400, s, s));
        walls.add(new Wall(8,350 + 4900, 400, s, s));
        walls.add(new Wall(8,450 + 4900, 500, s, s));
        walls.add(new Wall(8,500 + 4900, 500, s, s));
        walls.add(new Wall(8,600 + 4900, 600, s, s));
        walls.add(new Wall(8,650 + 4900, 600, s, s));
        for(int i = 0; i < 13; i++) walls.add(new Wall(9, 0 + 5600, 0 + i*50, s, s));
        return walls;
    }
    
}
