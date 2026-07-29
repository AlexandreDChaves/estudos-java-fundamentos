package Fundamentos;

public class VerificadorIdade {
    public static void main(String[] args) {
        int idade = 60;
        if(idade<18){
            System.out.println("Voce é menor de idade");
        } else if (idade>=18 && idade <=59) {
            System.out.println("Voce é maior de idade");
        }else {
            System.out.println("Voce é idoso");
        }
    }
}
