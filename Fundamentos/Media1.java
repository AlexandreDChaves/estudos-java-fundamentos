package Fundamentos;

import java.util.Scanner;

public class Media1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int soma = 0;
        for(int i =1;i<=5;i++){
            System.out.println("Digite um numero " + i + ":");
            int n = input.nextInt();
            soma+=n;
        }
        double media = soma/5.0;
        System.out.println("Media: " + media);
    }
}
