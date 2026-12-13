/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */

import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;


public class ProdutosDAO {
    
    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();
    
            public boolean cadastrarProduto (ProdutosDTO produto){

        conn = new conectaDAO().connectDB();
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        try {
            prep = conn.prepareStatement(sql);
            prep.setString(1, produto.getNome());
            prep.setInt(2, produto.getValor());
            prep.setString(3, produto.getStatus());
            prep.executeUpdate();
            prep.close();
            conn.close();
            return true;
        } catch (Exception erro) {
            System.out.println("Erro ao cadastrar: " + erro.getMessage());
            return false;
        }
    }
     public ArrayList<ProdutosDTO> listarProdutos(){

        listagem.clear();
        conn = new conectaDAO().connectDB();
        String sql = "SELECT * FROM produtos";

        try {
            prep = conn.prepareStatement(sql);
            resultset = prep.executeQuery();

            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));
                listagem.add(produto);
            }

            resultset.close();
            prep.close();
            conn.close();
        } catch (Exception erro) {
            System.out.println("Erro ao listar: " + erro.getMessage());
        }

         
             return listagem;
    }   

    public boolean venderProduto(int id){

        conn = new conectaDAO().connectDB();
        String sql = "UPDATE produtos SET status = 'Vendido' WHERE id = ? AND status = 'A Venda'";

        try {
            prep = conn.prepareStatement(sql);
            prep.setInt(1, id);
            int linhas = prep.executeUpdate();
            prep.close();
            conn.close();
            return linhas > 0;
        } catch (Exception erro) {
            System.out.println("Erro ao vender: " + erro.getMessage());
            return false;
        }
    }
    public ArrayList<ProdutosDTO> listarProdutosVendidos(){

        ArrayList<ProdutosDTO> vendidos = new ArrayList<>();
        conn = new conectaDAO().connectDB();
        String sql = "SELECT * FROM produtos WHERE status = 'Vendido'";

        try {
            prep = conn.prepareStatement(sql);
            resultset = prep.executeQuery();

            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));
                vendidos.add(produto);
            }

            resultset.close();
            prep.close();
            conn.close();
        } catch (Exception erro) {
            System.out.println("Erro ao listar vendidos: " + erro.getMessage());
        }

        return vendidos;
    }
}