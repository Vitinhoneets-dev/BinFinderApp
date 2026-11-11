package org.aplicacao.dao;

import org.aplicacao.Sessao;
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

    public static String buscaUsuario(String email, String operacao) {

        String coluna = switch (operacao) {
            case "id", "nome", "endereco", "email" -> operacao;
            default -> null;
        };

        if (coluna == null) {
            System.out.println("buscaUsuario: operacao invalida -> " + operacao);
            return null;
        }

        String sql = "SELECT " + coluna + " FROM usuarios WHERE email = ?";

        try (Connection conn = Database.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(coluna);
                }
                System.out.println("buscaUsuario: nenhum usuario com email=[" + email + "]");
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return null;
    }

    public static String updateUserInfo (String operacao, String troca) {

        String coluna = switch (operacao) {
            case "nome"     -> "nome";
            case "endereco" -> "endereco";
            case "email"    -> "email";
            case "senha"    -> "senha";
            default -> null;
        };

        if (coluna == null) {
            return "erro";
        }

        String idUser = Sessao.userId;

        String sql = "UPDATE usuarios SET " + coluna + " = ? WHERE id = ?";

        try (Connection conn = Database.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, troca);
            ps.setString(2, idUser);

            int linhas = ps.executeUpdate();
            return "usuario atualizado"; // true se algum usuário foi atualizado

        } catch (SQLException ex) {
            ex.printStackTrace();
            return "erro";
        }
    }
    public static boolean delete(String userEmail) {

        String sql = "DELETE FROM usuarios WHERE email = ?";

        try (Connection conn = Database.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, userEmail);

            ps.executeUpdate();
            System.out.println("usuario deletado!");
            return true;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return true;
        }
    }
}

