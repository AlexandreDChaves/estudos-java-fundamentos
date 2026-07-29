package Fundamentos;

public class Intervalo {
    public static void main(String[] args) {

        int n = 4;
        int in = 0;
        int out = 0;
        for(int i = 0; i<n; i++){
            int x = 34;

            if(x>= 10 && x <=20){
                in++;
            }else {
                out++;
            }
        }

        System.out.println(in);
        System.out.println(out);
    }
}
