package org.aplicacao.dao;

import org.aplicacao.database.Database;
import org.aplicacao.model.Usuario;

import java.sql.*;

public class UsuarioDao {

    public void cadastrar(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO usuarios (nome, email, senha, endereco) VALUES (?, ?, ?, ?)";
        try (Connection c = Database.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getSenha());
            ps.setString(4, usuario.getEndereco());
            ps.executeUpdate();
        }
    }

    public boolean autenticar(String email, String senha) throws SQLException {
        String sql = "SELECT 1 FROM usuarios WHERE email = ? AND senha = ?";
        try (Connection c = Database.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, senha);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean emailExiste(String email) throws SQLException {
        String sql = "SELECT 1 FROM usuarios WHERE email = ?";
        try (Connection c = Database.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public static String buscaUsuario(String nome) throws Exception {
        String volta = "";

        //Abre a conexão e cria o Statement
        try (Connection c = Database.conectar()) {

            Connection conn = Database.conectar();
            Statement stmt = conn.createStatement();


            //Define o termo de busca direto na query (cuidado com aspas simples)

            String nomeBuscado = nome;
            String sql = "SELECT * FROM usuarios WHERE nome = '" + nomeBuscado + "'";


            //Executa e lê os dados

            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {

                volta = (" ID: " + rs.getString("id") + " | Nome: " + rs.getString("nome") +  " | Email: " + rs.getString("email") + " | Endereço: " + rs.getString("endereco"));

                volta = volta.toString();
            }

            //Fecha tudo de uma vez
            rs.close();
            stmt.close();
            conn.close();


            return volta;

        }
    }
}