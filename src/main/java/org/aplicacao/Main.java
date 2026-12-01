package org.aplicacao;

import org.aplicacao.database.Database;
import org.aplicacao.database.DatabaseMaterial;
import org.aplicacao.ui.Menu;
import org.aplicacao.ui.MenuApp;
import java.util.Scanner;
import java.util.Timer;


public class Main {

    void main(String[] args) throws Exception {

        Menu menu = new Menu();
        MenuApp menuApp = new MenuApp();
        Scanner sc = new Scanner(System.in);


        if (menu.iniciar() != "not") {
            Database.iniciar();
            DatabaseMaterial.iniciar();
            menuApp.iniciar();
        } else {
            System.out.println("Programa encerrado.");
        }
    }
}

