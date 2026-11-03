package org.aplicacao.database;

import java.sql.*;

public class Database {
    private static final String URL = "jdbc:sqlite:usuarios.db";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void iniciar() throws SQLException {
        String sql = """
            CREATE TABLE IF NOT EXISTS usuarios (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nome TEXT NOT NULL,
                email TEXT NOT NULL UNIQUE,
                senha TEXT NOT NULL,
                endereco TEXT NOT NULL                            
            )
            """;
        try (Connection c = conectar(); Statement st = c.createStatement()) {
            st.execute(sql);
        }
    }
}