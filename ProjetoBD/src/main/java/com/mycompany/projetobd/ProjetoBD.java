/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.projetobd;

import java.sql.Connection;
import java.sql.DriverManager;

import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author Aluno
 */
public class ProjetoBD {
        private static final String URL = "jdbc:mysql//127.0.0.1:3306/NovoBanco";
        private static final String USER = "root";
        private static final String SENHA = "1234";

         public static Connection conectar() {
                
               
                try {
                   Connection conexao = DriverManager.getConnection(URL, USER, SENHA);
                    String sql = null;
                   PreparedStatement statement = conexao.prepareStatement(sql);
                   statement.executeUpdate();
                   
            return conexao;
            
          } catch (SQLException e){
            return null;
          }
       
                
        }
    public static void main(String[] args) {
        conectar();
       
    

    }
}
