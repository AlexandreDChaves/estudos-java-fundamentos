package Fundamentos;

public class contaTelefone {
    public static void main(String[] args) {

        double conta = 50;
        int minutos = 159;

        if(minutos > 100) {
            conta +=  (minutos - 100) *2;
        }
        System.out.printf("Valor da conta = R$ %.2f%n", conta);
    }
}
