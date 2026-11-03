package org.aplicacao;

import org.aplicacao.ui.Menu;
import org.aplicacao.ui.Cores;

import java.sql.ResultSet;

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();

        if (menu.iniciar()) {
            // o código segue daqui depois do login
            System.out.printf(Cores.VERDE + "\nBem-vindo ao sistema!" + Cores.RESET);
            // ... resto do programa ...




















        } else {
            System.out.println("Programa encerrado.");
        }
    }
}