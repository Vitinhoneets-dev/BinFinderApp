package org.aplicacao;

import org.aplicacao.ui.Menu;

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();

        if (menu.iniciar()) {
            // o código segue daqui depois do login
            System.out.println("Bem-vindo ao sistema!");
            // ... resto do programa ...
        } else {
            System.out.println("Programa encerrado.");
        }
    }
}