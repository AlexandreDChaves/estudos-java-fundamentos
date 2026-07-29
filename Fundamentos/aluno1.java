package Fundamentos;
import java.util.Scanner;
public class aluno1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Informe a quantidade de alunos: ");
        int quantidadeAlunos = input.nextInt();

        System.out.println("Digite a quantidade de notas: ");
        int quantidadeNotas = input.nextInt();

        double[][] notasTurma = new double[quantidadeAlunos][quantidadeNotas];
        double[] medias = new double[quantidadeAlunos];

        for(int a = 0; a<quantidadeAlunos; a++){
            for(int n = 0; n<quantidadeNotas; n++){
                System.out.printf("Informe a nota %d do aluno %d: ", n + 1, a + 1);
                notasTurma[a][n] = input.nextDouble();
            }
        }

        for(int a =0; a<quantidadeAlunos; a++){
            double soma = 0;

            for(int n = 0; n<quantidadeNotas; n++){
                soma += notasTurma[a][n];
            }
            medias[a] = soma / quantidadeNotas;

            System.out.printf("A média do aluno %d é: %.2f\n", (a + 1), medias[a]);
        }
        input.close();


    }
}
