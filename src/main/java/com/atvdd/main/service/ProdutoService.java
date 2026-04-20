/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.atvdd.main.service;


import com.atvdd.main.model.ProdutoBean;
import com.atvdd.main.reposiroty.ProdutoDAO;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Aluno
 */
@Service
public class ProdutoService {
    
    @Autowired
    private ProdutoDAO repository;
    
    public List<ProdutoBean> listarTudo(){
        return repository.listarTudo();
    }
    
    public ProdutoBean buscarId(int id) {
        return repository.buscarId(id);
    }
    
    public void editar(ProdutoBean produto) {
        repository.editar(produto);
    }
    
    public void addProduto(ProdutoBean produto) {
        repository.addProduto(produto);
    }
}
