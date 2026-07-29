package Fundamentos;
import java.util.Scanner;

public class Mercado {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Digite a quantidade de produtos: ");
        int n = input.nextInt();

        double total = 0.0;

        for(int i =0; i<n;i++){
            System.out.println("Digite o valor do produto " + (i+1) + ":");
            double valor = input.nextDouble();
            total+= valor;
        }
        System.out.printf("Total da compra: R$ %.2f \n", total);
        input.close();
    }
}
