package Fundamentos;
import java.util.Scanner;

public class CaixaEletronico {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double saldo = 1000.00;
        int opcao;
        double valor;

        do {
            System.out.println("\n************Banco Java***********");
            System.out.println("1. Consultar Saldo");
            System.out.println("2. Sacar");
            System.out.println("3. Depositar");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = input.nextInt();

            if(opcao == 1){
                System.out.println("Saldo atual: " + saldo);
            }else if(opcao == 2){
                System.out.println("Quanto deseja sacar? ");
                valor = input.nextDouble();
                if(valor > saldo){
                    System.out.println("Saldo insuficiente");
                }else{
                    saldo-=valor;
                }
            }else if(opcao == 3){
                System.out.println("Quanto deseja depositar: ");
                valor = input.nextDouble();
                saldo += valor;
                System.out.println("Déposito realizado com sucesso ");
            }else if(opcao == 4){
                System.out.println("Encerrando o sietema... Obrigado");
            }else{
                System.out.println("Opção invalida, tente novamente");
            }
        }while (opcao != 4);

        input.close();
    }
}
