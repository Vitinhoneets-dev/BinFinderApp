package org.aplicacao.database;

import java.sql.*;

public class DatabaseMaterial {
    private static final String URL = "jdbc:sqlite:material.db";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void iniciar() throws SQLException {
        String sql = """
            CREATE TABLE IF NOT EXISTS material (
                idItem TEXT PRIMARY KEY,
                quantidade TEXT NOT NULL,
                item TEXT NOT NULL,
                descricao TEXT NOT NULL,
                enderecoItem TEXT NOT NULL,
                idUser TEXT NOT NULL                            
            )
            """;
        try (Connection c = conectar(); Statement st = c.createStatement()) {
            st.execute(sql);
        }
    }
}
