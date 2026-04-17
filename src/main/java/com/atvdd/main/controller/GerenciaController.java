/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.atvdd.main.controller;

import com.atvdd.main.model.ProdutoBean;
import com.atvdd.main.service.ProdutoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 *
 * @author Aluno
 */
@Controller
public class GerenciaController {
    
    @Autowired
    private ProdutoService service;
    
    @GetMapping("/produtos")
    public String getGerencia(Model model){
        List<ProdutoBean> lista = service.listarTudo();
        model.addAttribute("lista", lista);
        return "produtos";
    }
    
}
