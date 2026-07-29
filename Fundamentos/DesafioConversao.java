package Fundamentos;

import java.util.Scanner;

public class DesafioConversao {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Digite o primeiro salario: ");
        String sal1 = input.nextLine();

        System.out.println("Digite o segundo salario: ");
        String sal2 = input.nextLine();

        System.out.println("Digite o terceiro salario: ");
        String sal3 = input.nextLine();

        double salario1 = Double.parseDouble(sal1);
        double salario2 = Double.parseDouble(sal2);
        double salario3 = Double.parseDouble(sal3);

        double mediasalario = (salario1 + salario2 + salario3) /3;

        System.out.println(mediasalario);
    }
}
