/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.trabalho_finalv2.util;

import javax.persistence.*;

/**
 *
 * @author Matheus Lourenço
 */
public class GerarBanco {
    
    static GerarBanco banco;
    public EntityManager manager;
    private final EntityManagerFactory factory;
    
    private GerarBanco() {
    
        factory = Persistence.createEntityManagerFactory("com.mycompany_Trabalho_Final_jar_1.0.0PU");
        manager = factory.createEntityManager();
    }
    
    public static GerarBanco getInstance(){
        if(banco == null){
            
            banco = new GerarBanco();
            
        }
        
        return banco;
    }
}
