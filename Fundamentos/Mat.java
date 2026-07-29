package Fundamentos;
import java.util.Scanner;
public class Mat {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int opcao = 0;
        int n1 = 0;
        int n2 = 0;
        int cal = 0;
        while (opcao != 3){
            System.out.println("Menu");
            System.out.println("1-Somar");
            System.out.println("2-Subtrair");
            System.out.println("3-Sair");
            opcao = input.nextInt();
            if(opcao == 3){
                break;
            }
            System.out.println();
            System.out.println("Digite um numero: ");
            n1 = input.nextInt();
            System.out.println("Digite outro numero: ");
            n2 = input.nextInt();
            if(opcao == 1){
                cal = n1 + n2;
                System.out.println(cal);
            } else if (opcao == 2) {
                cal = n1 - n2;
                System.out.println(cal);
            }
        }


    }
}
