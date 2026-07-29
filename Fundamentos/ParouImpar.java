package Fundamentos;

public class ParouImpar {
    public static void main(String[] args) {

        int x = 0;
        if(x%2==0){
            System.out.println("Par");
        }else{
            System.out.println("Impar");
        }

        int a = 6;
        int b = 25;
        if(a%b==0 || b%a==0){
            System.out.println("multiplos");
        }else{
            System.out.println("Não multiplos");
        }

        int horainicial = 2;
        int horafinal = 16;
        int duracao;
        if(horainicial<horafinal){
            duracao = horafinal - horainicial;

        }else{
            duracao = 24 - horainicial + horafinal;
        }
        System.out.println("O jogo durou " + duracao + " horas");
    }
}
