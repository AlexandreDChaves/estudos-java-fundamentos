package Fundamentos;

import java.util.Scanner;

public class Validacao {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Digite um numero entre 1 a 10: ");
        int numero = input.nextInt();

        while (numero<1||numero>10){
            System.out.println("Numero invalido");
            System.out.println("Digite um numero entre 1 a 10: ");
            numero = input.nextInt();
        }
        System.out.println("Numero valido");
    }
}
