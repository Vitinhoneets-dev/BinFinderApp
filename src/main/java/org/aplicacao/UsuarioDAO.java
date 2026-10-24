package org.aplicacao;

import java.sql.*;

public class UsuarioDAO {
    private static final String URL = "jdbc:sqlite:dados.db";

    public UsuarioDAO() throws SQLException {
        try (Connection c = DriverManager.getConnection(URL);
             Statement s = c.createStatement()) {
            s.execute("""
                CREATE TABLE IF NOT EXISTS usuarios (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    email TEXT UNIQUE NOT NULL,
                    senha_hash TEXT NOT NULL
                )""");
        }
    }

    public void cadastrar(String email, String senhaHash) throws SQLException {
        String sql = "INSERT INTO usuarios (email, senha_hash) VALUES (?, ?)";
        try (Connection c = DriverManager.getConnection(URL);
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, email);
            p.setString(2, senhaHash);
            p.executeUpdate();
        }
    }

    public String buscarHash(String email) throws SQLException {
        String sql = "SELECT senha_hash FROM usuarios WHERE email = ?";
        try (Connection c = DriverManager.getConnection(URL);
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, email);
            ResultSet rs = p.executeQuery();
            return rs.next() ? rs.getString("senha_hash") : null;
        }
    }
}
