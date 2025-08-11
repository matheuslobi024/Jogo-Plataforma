package com.mycompany.trabalho_finalv2.model.rn;

import com.mycompany.trabalho_finalv2.model.dao.WallDAO;
import com.mycompany.trabalho_finalv2.model.vo.Wall;
import java.util.List;

public class WallRN {

    private WallDAO wallDAO;

    public WallRN() {
        this.wallDAO = new WallDAO();
    }

    public void inserirWall(List<Wall> walls) {
        wallDAO.inserir(walls);
    }

    public void atualizarWall(Wall wall) {
        wallDAO.atualizar(wall);
    }

    public void excluirWall(Wall wall) {
        wallDAO.excluir(wall);
    }

    public List<Wall> listarWalls() {
        return wallDAO.listar();
    }
    
    public List<Wall> listarWallsPorTerrain(int terrain) {
        return wallDAO.listarPorTerrain(terrain);
    }
}