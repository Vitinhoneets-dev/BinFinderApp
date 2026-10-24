package org.aplicacao;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        String email;
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite seu email: ");
        email = sc.nextLine();

        String emailString = email.toString();

        boolean result = Validador.validarEmail(emailString);

        if (result) {
            System.out.println("Email valido");

        } else {
            System.out.println("Email invalido");
        }
    }}

