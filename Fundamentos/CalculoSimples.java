package Fundamentos;
import java.util.Scanner;

public class CalculoSimples {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int peca = input.nextInt();
        int quantidadePeca = input.nextInt();
        double valorPeca = input.nextDouble();
        double valorTotal = quantidadePeca * valorPeca;
        int peca1 = input.nextInt();
        int quantidadePeca1 = input.nextInt();
        double valorPeca1 = input.nextDouble();
        double valorTotal1 = quantidadePeca1 * valorPeca1;
        double soma = valorTotal + valorTotal1;
        System.out.printf("VALOR A PAGAR: R$ %.2f\n", soma);

        input.close();
    }
}
