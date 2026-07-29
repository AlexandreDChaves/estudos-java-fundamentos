package Fundamentos;
import java.util.Scanner;
public class Calculadora {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);


        System.out.println("Digite um numero: ");
       String valor1 = input.nextLine();
       int n1 = Integer.parseInt(valor1);
        System.out.println("Digite outro numero: ");
        String valor2 = input.nextLine();
        int n2 = Integer.parseInt(valor2);
        System.out.println("Informe a operação: (+,-,*,/): ");
        String valorOpe = input.nextLine();
        int resultado = "+".equals(valorOpe) ? n1 + n2 : 0;
        resultado = "-".equals(valorOpe) ? n1 - n2 : resultado;
        resultado = "*".equals(valorOpe) ? n1 * n2 : resultado;
        resultado = "/".equals(valorOpe) ? n1 / n2 : resultado;
        System.out.println("Resultado é :" + resultado);
        input.close();

    }
}
