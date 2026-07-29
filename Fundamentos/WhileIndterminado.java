package Fundamentos;

import java.util.Scanner;

public class WhileIndterminado {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String comando = "";

        while (!comando.equals("sair")){
            System.out.print("Digite o comando: ");
            comando = input.nextLine();
            System.out.println("Comando: " + comando);
        }
        System.out.println("Fim!");
        input.close();
    }
}
