package Fundamentos;

import java.util.Scanner;

public class SomaNumeros {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int soma = 0;

        System.out.println("Digite um numero");
        int n = input.nextInt();

        while (n!=0){
            soma+=n;
            System.out.println("Digite outro numero: ");
            n = input.nextInt();
        }
        System.out.println(soma);


    }
}
