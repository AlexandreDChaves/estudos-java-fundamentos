package Fundamentos;

public class tabuada {
    public static void main(String[] args) {
        int numero = 8;

        for(int x = 1; x<= 10; x++){
            //System.out.printf("%2d |", x);
            for(int z = 1; z<=10; z++){
                //System.out.printf("%4d", x*z);
                System.out.println(z + " X " + x + " = " + (z * x));

            }
            //System.out.println();
            //System.out.println(z + " X " + x + " = " + (z * x));

        }
    }
}
