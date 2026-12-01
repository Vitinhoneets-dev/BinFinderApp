package org.aplicacao;


import org.aplicacao.dao.UsuarioDao;
import org.aplicacao.database.Database;
import org.aplicacao.database.DatabaseMaterial;
import org.aplicacao.model.Usuario;

import java.util.Locale;

public class login {

    public static String cadastrarNovoUsuario(String nome, String email, String senha, String endereco) {
        String status = "";
        try {
            Database.iniciar();
            DatabaseMaterial.iniciar();
            UsuarioDao dao = new UsuarioDao();

//            System.out.println(Validador.validarSenha(senha));

            //VALIDADORES:
            //validar se o email contem dominio pelo validador
            Boolean emailValido = Validador.validarEmail(email);
            //validar se a senha e de um fomato valido
            String senhaValida = Validador.validarSenha(senha);
            //valida se o email já existe
            boolean emailDuplicado;


            if (!emailValido) {
                System.out.println("E-mail inválido, tente novamente.");
            } else if (!senhaValida.equals("senha valida")) {
                System.out.println(senhaValida); // mensagem explicando o que está errado na senha
            } else if (dao.emailExiste(email)) {
                System.out.println("Este e-mail já está cadastrado, tente novamente.");
            } else {
                dao.cadastrar(new Usuario(nome, email, senha, endereco));
//                System.out.println("Usuário cadastrado!");
                status = "Usuário cadastrado!";
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
            status = "erro";
        }
        return status;
    }
    public static boolean autenticarLogin(String email, String senha) {
        UsuarioDao dao = new UsuarioDao();
        boolean status = false;
        email.toLowerCase();
        try {
            if (dao.autenticar(email, senha)) {
                status = true;
            }
            return status;

        }catch (Exception e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
        }
        return status;
    }
}
