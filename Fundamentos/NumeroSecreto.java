package Fundamentos;
import java.util.Scanner;
public class NumeroSecreto {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int secreto = (int) (Math.random() *11);
        System.out.println("Digite um numero de 0 a 10: ");
        int n = input.nextInt();
        if(secreto>n){
            System.out.println("numero secreto maior");
        }else {
            System.out.println("Numero secreto menor");
        }
        System.out.println(secreto);

    }
}
