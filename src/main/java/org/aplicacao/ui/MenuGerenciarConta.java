package org.aplicacao.ui;

import java.sql.SQLException;
import java.sql.SQLOutput;
import java.util.Scanner;

import jdk.swing.interop.SwingInterOpUtils;
import org.aplicacao.Sessao;
import org.aplicacao.Validador;
import org.aplicacao.dao.UsuarioDao;

public class MenuGerenciarConta {
    private static final int LARGURA = 36;

    private final Scanner scanner = new Scanner(System.in);

    public boolean iniciar() {
        UsuarioDao dao = new UsuarioDao();

        while (true) {
            exibir();
            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1" -> {
                    System.out.println("Digite sua senha: ");
                    String senha = scanner.nextLine();
                    try {
                        boolean autentication = dao.autenticar(Sessao.userEmail, senha);

                        if (autentication) {

                            System.out.println("Digite a nova senha: ");
                            String senha1 = scanner.nextLine();
                            System.out.println("Confime a nova senha: ");
                            String senha2 = scanner.nextLine();


                            if (Validador.validarSenha(senha2) == "senha valida") {
                                if (senha1.equals(senha2)) {
                                    UsuarioDao.updateUserInfo("senha", senha2);
                                    System.out.println("Senha atualizada com sucesso!");
                                    return true;
                                }
                            } else {
                                System.out.println("Erro");
                                System.out.println(Validador.validarSenha(senha2));
                            }
                        }else{
                            System.out.println(Cores.VERMELHO + "Senha incorreta!" + Cores.RESET);
                        }
                    }catch(SQLException e){
                        throw new RuntimeException(e);
                    }
                }
                case "2" -> {
                    System.out.println("Digite sua senha: ");
                    String senha = scanner.nextLine();
                    try {
                        boolean autentication = dao.autenticar(Sessao.userEmail, senha);

                        if (autentication) {

                            System.out.println("Digite o novo nome de usuario: ");
                            String nome = scanner.nextLine();
                            System.out.println("Confirme o novo nome de usuario: ");
                            String nome2 = scanner.nextLine();

                            if (nome.equals(nome2)) {
                                UsuarioDao.updateUserInfo("nome", nome);
                                System.out.println("Nome atualizado com sucesso!");
                                return true;

                            }else{
                                System.out.println("Erro\n os dois nomes nomes não estão iguais :(");
                            }


                        }else{
                            System.out.println(Cores.VERMELHO + "Senha incorreta!" + Cores.RESET);
                        }
                    }catch(SQLException e){
                        throw new RuntimeException(e);
                    }

                }
                case "3" -> {
                    System.out.println("Digite sua senha: ");
                    String senha = scanner.nextLine();
                    try {
                        boolean autentication = dao.autenticar(Sessao.userEmail, senha);

                        if (autentication) {

                            System.out.println("Endereço anterior --> " + Sessao.userName);
                            System.out.println("Digite o novo nome de endereço: ");

                            System.out.println("Número: ");
                            String numero = scanner.nextLine();

                            System.out.println("Rua: ");
                            String rua = scanner.nextLine();

                            System.out.println("Bairro: ");
                            String bairro = scanner.nextLine();

                            System.out.println("Cidade: ");
                            String cidade = scanner.nextLine();

                            System.out.println("Estado: ");
                            String estado = scanner.nextLine();

                            System.out.println("CEP: ");
                            String cep = scanner.nextLine();

                            String adress = (numero + ", " + rua + ", " + bairro + ", " + cidade + ", " + estado + ", -" + cep);

                            System.out.println("confirmar o novo endereço?\n" + Cores.AMARELO + adress + Cores.RESET + "\n  '");

                            if (scanner.nextLine().equals("sim")) {
                                UsuarioDao.updateUserInfo("endereco", adress);
                                System.out.println("Endereço alterado com sucesso !");
                                return true;
                            }else {
                                System.out.println(Cores.VERMELHO + "Senha incorreta!" + Cores.RESET);
                            }
                        }
                    }catch(SQLException e){
                        throw new RuntimeException(e);
                    }
                }
                case "4" -> {
                    System.out.println("Digite sua senha: ");
                    String senha = scanner.nextLine();
                    try {
                        boolean autentication = dao.autenticar(Sessao.userEmail, senha);

                        if (autentication) {
                            System.out.println("Digite o novo email: ");
                            String email1 = scanner.nextLine();
                            System.out.println("Confirme o email: ");
                            String email2 = scanner.nextLine();

                            if (email1.equals(email2) && Validador.validarEmail(email1)) {
                                UsuarioDao.updateUserInfo("email",email1 );
                                System.out.println("Email alterado com sucesso !");
                                return true;
                            }
                        } else {
                            System.out.println(Cores.VERMELHO + "Senha incorreta!" + Cores.RESET);
                        }
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                }
                case "5" -> {
                    System.out.println("Digite sua senha: ");
                    String senha = scanner.nextLine();
                    try {
                        boolean autentication = dao.autenticar(Sessao.userEmail, senha);

                        if (autentication) {
                            dao.delete(Sessao.userEmail);
                            System.out.println("Usuario deletado com sucesso !");
                            System.exit(0);
                            return true;
                        } else {
                            System.out.println(Cores.VERMELHO + "Senha incorreta!" + Cores.RESET);
                        }
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }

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
        System.out.println(centralizar("GERENCIAMENTO DE CONTA"));
        System.out.println(centralizar("USUARIO " + Sessao.userEmail ));
        System.out.println("╠" + "═".repeat(LARGURA) + "╣");
        System.out.println(linha(""));
        System.out.println(linha("   [1]  Alterar senha"));
        System.out.println(linha("   [2]  Alterar nome de usuario"));
        System.out.println(linha("   [3]  Alterar endereço"));
        System.out.println(linha("   [4]  Alterar email"));
        System.out.println(linha("   [5]  Excluir conta"));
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