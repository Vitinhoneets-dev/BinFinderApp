package org.aplicacao.ui;


import org.aplicacao.Sessao;
import java.util.Scanner;

public class MenuApp {
    private static final int LARGURA = 36;

    private final Scanner scanner = new Scanner(System.in);
    private final MenuGerenciarConta menuConta = new MenuGerenciarConta();
    private final MenuMaterial menuMaterial = new MenuMaterial();


    public boolean iniciar() {
        while (true) {
            exibir();
            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1" -> {
                    menuConta.iniciar();
                    break;
                }
                case "2" -> {
                    menuMaterial.iniciar();
                }
                case "0" -> {
                    System.out.println(Cores.AMARELO + "\nAté logo!" + Cores.RESET);
                    return false;
                }
                default -> System.out.println(Cores.VERMELHO + "\nOpção inválida, tente novamente." + Cores.RESET);
            }
        }
    }


    //UI do menu:
    private void exibir() {
        System.out.println();
        System.out.println(Cores.CIANO + "╔" + "═".repeat(LARGURA) + "╗");
        System.out.println(centralizar("BEM VINDO"));
        System.out.println(centralizar(Sessao.userName));
        System.out.println("╠" + "═".repeat(LARGURA) + "╣");
        System.out.println(linha(""));
        System.out.println(linha("   [1]  Gerenciar conta"));
        System.out.println(linha("   [2]  Materiais"));
        System.out.println(linha("   [0]  Sair"));
        System.out.println(linha(""));
        System.out.println("╚" + "═".repeat(LARGURA) + "╝" + Cores.RESET);
        System.out.print(Cores.AMARELO + "Escolha uma opção: " + Cores.RESET);
    }

    private String linha(String texto) {
        return "║" + String.format("%-" + LARGURA + "s", texto) + "║";
    }

    private String centralizar(String texto) {
        int espacos = (LARGURA - texto.length()) / 2;
        return linha(" ".repeat(espacos) + texto);
    }
}