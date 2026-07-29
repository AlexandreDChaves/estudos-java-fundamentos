package Fundamentos;

public class impar {
    public static void main(String[] args) {

        int n = 10;
        for(int x = 1; x<=n; x++){
            if(x%2!=0){
                System.out.println("O numero: " + x + " é ímpar");
            }else{
                System.out.println("O numero: " + x + " é par");
            }
        }
    }
}
