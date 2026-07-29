package Fundamentos;
import java.util.Scanner;

public class SenhaForte {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int senhaSecreta = 1234;
        int tentativa;

        do {
            System.out.println("Digite a senha de acesso: ");
            tentativa = input.nextInt();

            if(tentativa!= senhaSecreta){
                System.out.println("Senha incorreta, tente novamente: ");
            }

        }while (tentativa!= senhaSecreta);


        System.out.println("Acesso Permitido!");

        input.close();

    }
}
