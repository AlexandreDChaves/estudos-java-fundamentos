package Fundamentos;

public class EstruturaCondicional {
    public static void main(String[] args) {

        int media = 7;
        if(media >= 7){
            System.out.println("Aprovado");
        }else if (media>=5) {
            System.out.println("Recuperacao");
        }else {
            System.out.println("Reprovado");
        }

        switch (media){
            case 7:
                System.out.println("Aprovado");
                break;
            case 5:
                System.out.println("Recuoeracao");
                break;
            default:
                System.out.println("Reprovado");
        }

    }
}
