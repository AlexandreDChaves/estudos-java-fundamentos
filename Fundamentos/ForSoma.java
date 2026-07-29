package Fundamentos;
import java.util.Scanner;

public class ForSoma {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Digite a quantidade de numeros para somar: ");
        int n = input.nextInt();

        int soma = 0;
        for(int i = 0; i<n; i++){
            int x = input.nextInt();
            soma = soma + x;
        }
        System.out.println("Resultado da soma: " + soma);
        input.close();
    }
}
