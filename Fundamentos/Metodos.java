package Fundamentos;

public class Metodos {
    public static void main(String[] args) {
        meuMetodoSemArgumento();
        metodoComArgumento(" Teste");
        int resultado = calcularNumero(5,7);
        System.out.println("O resultado da soma é: " + resultado);
    }

    public static void meuMetodoSemArgumento() {
        System.out.println("Metodo sem argumento");

    }

    public static void metodoComArgumento(String argumento1) {
        System.out.println("Metodo com argumento" + argumento1);

    }

    public static int calcularNumero(int numero1, int numero2){
        int soma = numero1 + numero2;
        return  soma;
    }
}
