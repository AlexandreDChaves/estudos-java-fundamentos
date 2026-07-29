package Fundamentos;

import java.util.Scanner;

public class Numero {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int x = input.nextInt();
        double soma = 0.0;
        double media = 0.0;
        int quantidade = 0;
        int maiorNumero = 0;
        int menorNumero = 20;

        while (x > 0){
            soma = soma + x;//acumulador
            quantidade++;
            if(x>maiorNumero){
                maiorNumero = x;
            }
            if(x<menorNumero){
                menorNumero = x;
            }
            x = input.nextInt();
        }
        if(quantidade > 0){
            System.out.println("A soma dos valores vale: " + soma);
            media = soma / quantidade;
            System.out.println("A media dos numeros: " + media);
            System.out.println("Maior numero: " + maiorNumero);
            System.out.println("Menor numero: " + menorNumero);
        }else {
            System.out.println("Não há valores para serem calculados");
        }
    }
}
