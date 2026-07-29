package Fundamentos;

public class FuncoesMatematica {
    public static void main(String[] args) {

        double x = 3.0;
        double y = 4.0;
        double z = -5.0;
        double A,B,C;

        A = Math.sqrt(x);
        B = Math.abs(z);
        C = Math.pow(x,y);

        System.out.println("Raiz quadrada de " + x + " = " + A);
        System.out.println("Valor absoluto de " + z + " = " + B);
        System.out.println(x + " elevado a " + y + " = " + C);
    }
}
