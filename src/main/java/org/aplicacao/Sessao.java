package org.aplicacao;

public class Sessao {
    public static String userId;
    public static String userName;
    public static String userEmail;
    public static String userAdress;

    public static void limpar() {
        userId = null;
        userName = null;
        userEmail = null;
        userAdress = null;
    }
}