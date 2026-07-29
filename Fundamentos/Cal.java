package Fundamentos;
import java.util.Scanner;
public class Cal {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("Digite a opção para calcular:\n (somar, subtrair, multiplicar, dividir ou sair: ");
            System.out.println("Digite a opção: ");
            String opcao = input.next().toLowerCase();

            if(opcao.equals("sair")){
                System.out.println("Fim da calculadora");
                break;
            }

            System.out.println("Digite um numero: ");
            int n1 = input.nextInt();
            System.out.println("Digite outro numero: ");
            int n2 = input.nextInt();
            int resultado = 0;

            switch (opcao) {
                case "somar":
                    resultado = n1 + n2;
                    System.out.println(resultado);
                    break;
                case "subtrair":
                    resultado = n1 - n2;
                    System.out.println(resultado);
                    break;
                case "multiplicar":
                    resultado = n1 * n2;
                    System.out.println(resultado);
                    break;
                case "dividir":
                    resultado = n1 / n2;
                    System.out.println(resultado);
                    break;
                default:
                    System.out.println("Opção incorreta");
            }
        }
        input.close();


    }
}
