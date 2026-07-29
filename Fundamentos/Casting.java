package Fundamentos;

public class Casting {
    public static void main(String[] args) {
        double salario = 12476.89;
        int valor = (int) salario;
        System.out.println(valor);

        Integer numero = 10;
        String numeroString = numero.toString();
        String numeroString1 = "1234";
        Integer numeroConvertido = Integer.parseInt(numeroString1);
        System.out.println(numeroString);
        System.out.println(numeroString1);
    }
}
