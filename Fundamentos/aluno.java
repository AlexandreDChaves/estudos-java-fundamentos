package Fundamentos;
import java.util.Arrays;
import java.util.Scanner;

public class aluno {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Quantidade de alunos: ");
        int quantidadeAlunos = input.nextInt();

        double[] notas = new double[quantidadeAlunos];

        for(int i = 0; i<notas.length; i++){
            System.out.printf("informe a nota do aluno %d: ", i + 1);
            notas[i] = input.nextDouble();
            input.nextLine();
        }

        double total = 0;

        for(double nota: notas){
            total += nota;
        }

        double media = total / quantidadeAlunos;

        System.out.println(Arrays.toString(notas));
        System.out.printf("A média da turma: %.2f", media);
        input.close();

    }

}
