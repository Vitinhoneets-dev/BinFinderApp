package org.aplicacao.ui;

import java.util.List;
import org.aplicacao.model.Material;
import org.aplicacao.dao.MaterialDao;
import org.aplicacao.dao.UsuarioDao;
import org.aplicacao.Sessao;

import java.sql.SQLException;
import java.util.Scanner;

public class MenuMaterial {
    private static final String TITULO = "BINFINDER APP";
    private static final int LARGURA = 36;

    private final Scanner scanner = new Scanner(System.in);


    public String iniciar() {
        while (true) {
            exibir();
            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1" -> {
                    System.out.println("Qual material sera postado ?");
                    String materialNome = scanner.nextLine().trim();
                    System.out.println("Descrição:");
                    String descricaoMaterial = scanner.nextLine();
                    System.out.println("Quantidade: ");
                    String quantidadeMaterial = scanner.nextLine();

                    try {
                        MaterialDao.cadastrar(materialNome, quantidadeMaterial, descricaoMaterial);
                        System.out.println(Cores.VERDE + "Material cadastrado com sucesso!" + Cores.RESET);
                    } catch (SQLException e) {
                        System.out.println(Cores.VERMELHO + Cores.NEGRITO + "erro" + Cores.RESET);
                        System.out.println(e.getMessage());
                    }

                }
                case "2" -> {
                    System.out.print("Qual material deseja buscar? ");
                    String busca = scanner.nextLine().trim();

                    try {
                        List<Material> resultado = MaterialDao.listarPorNome(busca);

                        if (resultado.isEmpty()) {
                            System.out.println("Nenhum material encontrado.");
                        } else {
                            System.out.println("\n===== RESULTADOS =====");
                            for (int i = 0; i < resultado.size(); i++) {
                                Material m = resultado.get(i);
                                System.out.println((i + 1) + ") " + m.getItem());
                                System.out.println("   Quantidade: " + m.getQuantidade());
                                System.out.println("   Descrição:  " + m.getDescricao());
                                System.out.println("   Endereço:   " + m.getEnderecoItem());
                                System.out.println();
                            }
                            System.out.println("0) Voltar");
                            System.out.print("Escolha uma opção: ");

                            try {
                                int escolha = Integer.parseInt(scanner.nextLine().trim());

                                if (escolha == 0) {
                                } else if (escolha >= 1 && escolha <= resultado.size()) {
                                    Material selecionado = resultado.get(escolha - 1);
                                    System.out.println("\nVocê escolheu: " + selecionado.getItem());
                                    // aqui você faz o que quiser com o item selecionado
                                    // ex: selecionado.getIdItem(), selecionado.getIdUser()
                                } else {
                                    System.out.println("Opção inválida.");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Digite apenas o número da opção.");
                            }
                        }
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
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

    private void exibir() {
        System.out.println();
        System.out.println(Cores.CIANO + "╔" + "═".repeat(LARGURA) + "╗");
        System.out.println(centralizar(TITULO));
        System.out.println("╠" + "═".repeat(LARGURA) + "╣");
        System.out.println(linha(""));
        System.out.println(linha("   [1]  Postar material"));
        System.out.println(linha("   [2]  Buscar material"));
        System.out.println(linha("   [3]  Gerenciar material"));
        System.out.println(linha("   [4]  Editar material"));
        System.out.println(linha("   [5]  Excluir material"));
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