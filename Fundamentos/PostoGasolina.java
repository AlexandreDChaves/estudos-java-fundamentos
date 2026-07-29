package Fundamentos;

import java.util.Scanner;

public class PostoGasolina {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int opcao = input.nextInt();

        while (opcao != 4) {

            switch (opcao) {
                case 1:
                    System.out.println("Alcool");
                    break;
                case 2:
                    System.out.println("Gasolina");
                    break;
                case 3:
                    System.out.println("Dissel");
                    break;
                case 4:
            }

            opcao = input.nextInt();

        }

        System.out.println("Fim");

    }
}
