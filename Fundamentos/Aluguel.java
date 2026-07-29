package Fundamentos;

import java.util.Scanner;

public class Aluguel {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String nome = scanner.next();
        System.out.println("Digite a cidade de destino: ");
        String cidade = scanner.next();
        final double valorkm = 2.20;
        int distaciakm = 0;
        double valorpassagem = 0.0;

        switch (cidade) {
            case "Piracicaba":
                distaciakm = 168;
                break;
            case "Muriae":
                distaciakm = 628;
                break;
            case "Niteroi":
                distaciakm = 424;
                break;
            case "Vitoria":
                distaciakm = 949;
                break;
            default:
                System.out.println("Cidade não atendida pela empresa ");
        }
        valorpassagem = distaciakm * valorkm;
        System.out.println(nome + " " + cidade + " " + distaciakm  + " "+ String.format("%.2f", valorpassagem));

    }
}
