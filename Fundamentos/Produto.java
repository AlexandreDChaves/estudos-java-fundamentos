package Fundamentos;

import java.util.Scanner;

public class Produto {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o nome do produto: ");
        String produto = scanner.next();
        System.out.println("Digite o valor do produto: ");
        double valorproduto = scanner.nextDouble();
        System.out.println("Digite o nome do estado (RJ/SP/MG) ");
        String nomeestado = scanner.next();
        double valorfrete = 0;

        switch (nomeestado) {
            case "SP":
                valorfrete = valorproduto * 0.10;
                break;
            case "RJ":
                valorfrete = valorproduto * 0.15;
                break;
            case "MG":
                valorfrete = valorproduto * 0.17;
                break;
            default:
                nomeestado = "Estado invalido";
        }
        System.out.println("Valor do frete: " + valorfrete);

        scanner.close();
    }
}
