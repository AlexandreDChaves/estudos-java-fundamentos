package Fundamentos;
import java.util.Scanner;
public class produto {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Informe a quantidade de produtos: ");
        int quantidadeProdutos = input.nextInt();

        System.out.println("Digite a quantidade do valor do produto: ");
        int valorProduto = input.nextInt();

        double[][] produtos = new double[quantidadeProdutos][valorProduto];
        double[] total = new double[quantidadeProdutos];

        for(int p = 0; p<quantidadeProdutos; p++){
            for(int v = 0; v<valorProduto;v++){
                System.out.printf("Informe o valor %d do produto %d: ", v+1, p+1);
                produtos[p][v] = input.nextDouble();
            }
        }

        for(int p =0; p<quantidadeProdutos;p++){
            double calculo = 0;

            for(int v=0; v<valorProduto;v++){
                calculo += produtos[p][v];
            }
            total[p] = calculo;

            System.out.printf("O valor total do produto %d é: %.2f\n", (p+1), total[p]);
        }
        input.close();
    }
}
