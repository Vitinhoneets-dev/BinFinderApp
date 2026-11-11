package org.aplicacao.ui;

import org.aplicacao.Validador;
import org.aplicacao.dao.UsuarioDao;
import org.aplicacao.login;
import org.aplicacao.Sessao;
import java.util.Scanner;

public class Menu {
    private static final String TITULO = "BINFINDER APP";
    private static final int LARGURA = 36;

    private final Scanner scanner = new Scanner(System.in);


    public String iniciar() {
        while (true) {
            exibir();
            String opcao = scanner.nextLine().trim();

            String email = "";

            switch (opcao) {
                case "1" -> {
                    System.out.println("Digite seu e-mail:");
                    email = scanner.nextLine().trim();
                    System.out.println("Digite sua senha:");
                    String senha = scanner.nextLine();

                    if (login.autenticarLogin(email, senha)) {
                        System.out.println(Cores.VERDE + "Login efetuado com sucesso" + Cores.RESET);
                        try {
                            carregarSessao(email);
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        return email;
                    } else {
                        System.out.println(Cores.VERMELHO + Cores.NEGRITO + "Login ou senha incorretos" + Cores.RESET);
                    }
                }
                case "2" -> {

                    System.out.println("Digite seu nome:");
                    String nome = scanner.nextLine().trim();
                    nome = nome.toLowerCase();

                    System.out.println("digite seu endereço:");
                    String endereco = Validador.coletaEndereco();
                    System.out.println("Digite seu e-mail:");
                    email = scanner.nextLine().trim();

                    System.out.println("Digite sua senha:");
                    String senha = scanner.nextLine();

                    String validacao = login.cadastrarNovoUsuario(nome, email, senha, endereco);
                    System.out.println(validacao);


                    if (validacao.equals("Usuário cadastrado!")) {   // use o texto exato do seu método
                        try {
                         carregarSessao(email);
                            System.out.println("id=" + Sessao.userId + " | nome=" + Sessao.userName + " | end=" + Sessao.userAdress);
                    } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        return email;
                    }
                }
                case "0" -> {
                    System.out.println(Cores.AMARELO + "\nAté logo!" + Cores.RESET);
                    Sessao.limpar();
                    return "not";
                }
                default -> System.out.println(Cores.VERMELHO + "\nOpção inválida, tente novamente." + Cores.RESET);
            }
        }
    }

    private void carregarSessao(String email) throws Exception{
        Sessao.userEmail  = email;
        Sessao.userAdress = UsuarioDao.buscaUsuario(email, "endereco");
        Sessao.userId     = UsuarioDao.buscaUsuario(email, "id");
        Sessao.userName   = UsuarioDao.buscaUsuario(email, "nome");
    }

    //UI do menu:
    private void exibir() {
        System.out.println();
        System.out.println(Cores.CIANO + "╔" + "═".repeat(LARGURA) + "╗");
        System.out.println(centralizar(TITULO));
        System.out.println("╠" + "═".repeat(LARGURA) + "╣");
        System.out.println(linha(""));
        System.out.println(linha("   [1]  Login"));
        System.out.println(linha("   [2]  Cadastro"));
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