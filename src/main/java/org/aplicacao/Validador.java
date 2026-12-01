package org.aplicacao;

import org.aplicacao.ui.Cores;

import javax.print.DocFlavor;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Validador {
    public static boolean validarEmail(String email) {

        email = email;
        email = email.replace(" ", "");

        Boolean[] status = new Boolean[1];

        String[] domains = new String[4];
        domains[0] = "@gmail.com";
        domains[1] = "@yahoo.com.br";
        domains[2] = "@icloud.com";
        domains[3] = "@microsoft.com";

        for(int i = 0; i < domains.length; i++){
            if(email.contains(domains[i])){
                status[0] = true;
                return status[0];
            }else {
                status[0] = false;
            }
        }

        return status[0];
    }

    public boolean validarCpf(String CPF) {
        // Remove caracteres não numéricos
        CPF = CPF.replaceAll("[^0-9]", "");

        // Considera-se erro CPF's formados por uma sequência de números iguais
        if (CPF.equals("00000000000") ||
                CPF.equals("11111111111") ||
                CPF.equals("22222222222") ||
                CPF.equals("33333333333") ||
                CPF.equals("44444444444") ||
                CPF.equals("55555555555") ||
                CPF.equals("66666666666") ||
                CPF.equals("77777777777") ||
                CPF.equals("88888888888") ||
                CPF.equals("99999999999") ||
                (CPF.length() != 11)) {
            return(false);
        }

        char dig10, dig11;
        int sm, i, r, num, peso;

        try {
            // Calculo do 1o. Digito Verificador
            sm = 0;
            peso = 10;
            for (i=0; i<9; i++) {
                num = (int)(CPF.charAt(i) - 48);
                sm = sm + (num * peso);
                peso = peso - 1;
            }

            r = 11 - (sm % 11);
            if ((r == 10) || (r == 11))
                dig10 = '0';
            else
                dig10 = (char)(r + 48);

            // Calculo do 2o. Digito Verificador
            sm = 0;
            peso = 11;
            for(i=0; i<10; i++) {
                num = (int)(CPF.charAt(i) - 48);
                sm = sm + (num * peso);
                peso = peso - 1;
            }

            r = 11 - (sm % 11);
            if ((r == 10) || (r == 11))
                dig11 = '0';
            else
                dig11 = (char)(r + 48);

            // Verifica se os dígitos calculados conferem com os dígitos informados.
            if ((dig10 == CPF.charAt(9)) && (dig11 == CPF.charAt(10)))
                return(true);
            else
                return(false);
        } catch (InputMismatchException e) {
            return(false);
        }
    }

    public static String validarSenha(String senha) {

        switch (senha) {
            case String s when s.length() < 8:
                return "Senha inválida: deve ter pelo menos 8 caracteres.";

            case String s when s.startsWith(" "):
                return"a senha não pode começãr com espaço em branco";


            //  .*          [A-Z]          .*
            //[Pode ter     [OBRIGATÓRIO:   [Pode ter
            //qualquer      ter uma letra   qualquer
            //coisa aqui]    maiúscula]     coisa aqui]
            case String s when !s.matches(".*[A-Z].*"):
                return "a senha precisa ter pelo menos uma letra maiuscula";

            //  .*          [0-9]          .*
            //[Pode ter     [OBRIGATÓRIO:   [Pode ter
            //qualquer        ter  um        qualquer
            //coisa aqui]      número ]     coisa aqui]
            case String s when !s.matches(".*[0-9].*"):
                return "a senha precisa ter pelo menos uma numero";

            case null:
                return "Senha não pode ser nula.";

            default:
                return "senha valida";
        }
    }

    public static String coletaEndereco(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Número: \n");
        String numero = sc.nextLine();

        System.out.println("Rua/logadouro: \n");
        String rua = sc.nextLine();

        System.out.println("Bairro: \n");
        String bairro = sc.nextLine();

        System.out.println("Cidade: \n");
        String cidade = sc.nextLine();

        System.out.println("Estado: \n");
        String estado = sc.nextLine();

        System.out.println("CEP: \2n");
        String cep = sc.nextLine();

        return "numero, rua, bairro, cidade, estado, cep";
    }

    public static String validarEndereco(int numero, String rua, String bairro, String cidade, String estado, String cep) {
        String endereco = numero + " " + rua +", "+ bairro +", "+ cidade +", "+ estado +", "+" -"+ cep;
        String numeroCasa =  ""+ numero;
        String ruaCasa =  ""+ rua;
        String bairroCasa =  ""+ bairro;
        String cidadeCasa =  ""+ cidade;
        String estadoCasa =  ""+ estado;
        String cepCasa =  ""+ cep;

        if (numeroCasa.isEmpty() || ruaCasa.isEmpty() || bairroCasa.isEmpty() || cidadeCasa.isEmpty() ||  estadoCasa.isEmpty() || cepCasa.isEmpty()) {
            return "Por favor preencha todos os campos";
        }if (numero <= 0) {
            return "insira um numero valido";
        }else{
            return endereco;
        }
    }
}
