package Fundamentos;
import java.util.Scanner;

public class EntradaDados {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String nome = input.next();
        System.out.println("Digite sua idade: ");
        int idade = input.nextInt();
        System.out.println("Digite o sexo: ");
        char sexo = input.next().charAt(0);
        input.close();
    }
}
