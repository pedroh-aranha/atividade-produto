/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.atvdd.main.reposiroty;

import com.atvdd.main.model.ProdutoBean;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Repository;


/**
 *
 * @author Aluno
 */
@Repository
public class ProdutoDAO {
    public List<ProdutoBean> listarTudo() {
        List<ProdutoBean> dados = new ArrayList();
            try{
                Connection conn = Conexao.conectar();
                PreparedStatement stmt = null;
                ResultSet rs = null;
                
                stmt = conn.prepareStatement("select * from produto");
                rs = stmt.executeQuery();
                
                while(rs.next()){
                    ProdutoBean produto = new ProdutoBean();
                    produto.setId(rs.getInt("id"));
                    produto.setNome(rs.getString("nome"));
                    produto.setCategoria(rs.getString("categoria"));
                    produto.setPreco(rs.getDouble("preco"));
                    produto.setEstoque(rs.getInt("estoque"));
                    
                    dados.add(produto);
                }
            } catch(SQLException e){
                e.printStackTrace();
            }
        return dados;
    }
    
    public ProdutoBean buscarId(int id) {
        ProdutoBean produto = new ProdutoBean();
        try{
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;
            ResultSet rs = null;
                
            stmt = conn.prepareStatement("select * from produto where id = ?");
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
                
            if(rs.next()) {
                produto.setId(rs.getInt("id"));
                produto.setNome(rs.getString("nome"));
                produto.setCategoria(rs.getString("categoria"));
                produto.setPreco(rs.getDouble("preco"));
                produto.setEstoque(rs.getInt("estoque"));
            }
            
        } catch(SQLException e){
            e.printStackTrace();
        }
         return produto;
    }
    
    public void editar(ProdutoBean produto) {
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;

            stmt = conn.prepareStatement("update produto set nome = ?, categoria = ?, preco = ?, estoque = ? where id = ?");

            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getCategoria());
            stmt.setDouble(3, produto.getPreco());
            stmt.setInt(4, produto.getEstoque());
            stmt.setInt(5, produto.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void addProduto(ProdutoBean produto) {
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO produto (nome, categoria, preco, estoque) VALUES (?, ?, ?, ?)"
            );
            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getCategoria());
            stmt.setDouble(3, produto.getPreco());
            stmt.setInt(4, produto.getEstoque());
            stmt.executeUpdate();
            
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
