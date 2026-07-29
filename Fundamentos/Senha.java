package Fundamentos;
import java.util.Scanner;

public class Senha {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String senha = input.nextLine();

        while (!senha.equals("acesso")){
            System.out.println("Digite a senha: ");
            senha = input.nextLine();
        }

        System.out.println("acesso permitido");
    }
}
