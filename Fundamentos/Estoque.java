package Fundamentos;

import java.util.Scanner;

public class Estoque {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Digite o codigo do produto: ");
        int codigoProduto = input.nextInt();
        System.out.println("Digite o codigo do produto: ");
        int codigoProduto1 = input.nextInt();
        System.out.println("Digite a quantidade de produtos: ");
        int quantidadeOrodutos = input.nextInt();
        System.out.println("Digite a quantidade de produtos: ");
        int quantidadeOrodutos1 = input.nextInt();
        System.out.println("Digite o valor do  produto: ");
        double valorProduto = input.nextDouble();
        System.out.println("Digite o valor do  produto: ");
        double valorProduto1 = input.nextDouble();
        double valorTotal = valorProduto * quantidadeOrodutos + valorProduto1 * quantidadeOrodutos1;
        System.out.printf("O valor total a ser pago: %.2f%n ",  valorTotal);

        input.close();
    }

}
