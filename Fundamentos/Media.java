package Fundamentos;

import java.util.Scanner;

public class Media {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String nome = scanner.nextLine();
        System.out.println(nome);
        System.out.println("Digite uma nota: ");
        int nota1 = scanner.nextInt();
        System.out.println("Digite outra nota: ");
        int nota2 = scanner.nextInt();
        int media = (nota1 + nota2)/2;
        if(media >= 6){
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }


        scanner.close();
    }
}
