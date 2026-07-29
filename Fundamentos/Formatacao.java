package Fundamentos;

public class Formatacao {
    public static void main(String[] args) {

        String produto1 = "Computador";
        String produto2 = "monitor";
        int idade = 30;
        int code = 5290;
        char sexo = 'F';
        double preco1 = 2100.0;
        double preco2 = 650.50;

        System.out.println("Produtos:\n");
        System.out.printf("%s" + " com o valor de " + "%.2f\n", produto1, preco1);
        System.out.printf("%s" + " com o valor de " + "%.2f\n", produto2, preco2);
        System.out.printf("Record: %d anos, %d e sexo: %c", idade, code, sexo);
    }
}
