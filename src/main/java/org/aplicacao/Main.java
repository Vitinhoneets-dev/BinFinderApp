package org.aplicacao;

import org.aplicacao.dao.UsuarioDao;
import org.aplicacao.ui.Menu;
import org.aplicacao.ui.Cores;

import java.sql.ResultSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Menu menu = new Menu();
        Scanner sc = new Scanner(System.in);

        String nome = "";

        if (menu.iniciar()) {
            // o código segue daqui depois do login
            System.out.printf(Cores.VERDE + "\nBem-vindo ao sistema!" + Cores.RESET);
            // ... resto do programa ...



            System.out.println("aaaaaaaaaaa");
            nome = sc.nextLine();

            UsuarioDao.buscaUsuario(nome);

            System.out.println(UsuarioDao.buscaUsuario(nome));




















        } else {
            System.out.println("Programa encerrado.");
        }
    }
}