package Fundamentos;

public class ContarNumeros {
    public static void main(String[] args) {
        int x = 0;
        while (x<=10){
            System.out.println(x);
            x = x +1;
        }
        System.out.println("_______________________________________________");

        int y = 10;
        while (y>-1){
            System.out.println(y);
            y = y-1;
        }
        System.out.println("_______________________________________");
        for(int i = 0; i<=10; i++){
            System.out.println(i);
        }
        System.out.println("_______________________________________");
        for(int i = 10; i>=0; i--){
            System.out.println(i);
        }
    }
}
