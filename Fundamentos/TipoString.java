package Fundamentos;

public class TipoString {

    public static void main(String[] args) {

        String nome = "Alex";
        int idade = 56;
        double salario = 2.250;

        String formatado = String.format("O senhor %s tem %d anos e recebe %.3f", nome, idade, salario);
        System.out.println(formatado);
    }
}
