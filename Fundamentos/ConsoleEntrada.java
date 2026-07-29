package Fundamentos;

import java.util.Scanner;

public class ConsoleEntrada {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int numero = input.nextInt();

        input.close();
    }
}
