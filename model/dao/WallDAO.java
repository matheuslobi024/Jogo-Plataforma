package com.mycompany.trabalho_finalv2.model.dao;

import com.mycompany.trabalho_finalv2.util.GerarBanco;
import com.mycompany.trabalho_finalv2.model.vo.Wall;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;

public class WallDAO {

    private EntityManager manager;

    public WallDAO() {
        this.manager = GerarBanco.getInstance().manager;
    }

    public void inserir(List<Wall> walls) {
        EntityTransaction tx = manager.getTransaction();
        tx.begin();
        for(Wall wall: walls){
            manager.persist(wall);
        }
        tx.commit();
    }

    public void atualizar(Wall wall) {
        EntityTransaction tx = manager.getTransaction();
        tx.begin();
        manager.merge(wall);
        tx.commit();
    }

    public void excluir(Wall wall) {
        EntityTransaction tx = manager.getTransaction();
        tx.begin();
        manager.remove(manager.contains(wall) ? wall : manager.merge(wall));
        tx.commit();
    }

    public List<Wall> listar() {
        TypedQuery<Wall> query = manager.createQuery("SELECT w FROM Wall w", Wall.class);
        return query.getResultList();
    }
    
    public List<Wall> listarPorTerrain(int terrain) {
        TypedQuery<Wall> query = manager.createQuery("SELECT w FROM Wall w WHERE w.terrain = :terrain", Wall.class);
        query.setParameter("terrain", terrain);
        return query.getResultList();
    }
}
