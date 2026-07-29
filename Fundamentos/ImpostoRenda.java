package Fundamentos;

public class ImpostoRenda {
    public static void main(String[] args) {
        double salario = 3002.00;
        int salariocon = (int) Math.round(salario);

        if(salario<=2000.00){
            System.out.println("Isento");
        } else if (salariocon>2000.00 && salariocon <=3000.00) {
            int imposto = (salariocon * 8)/100;
            System.out.println(imposto);
        }
    }
}
