package Fundamentos;

public class array {
    public static void main(String[] args) {

        int [] idades = new int[3];
        int [] numeros = {1,2,3,4,5};
        int [] num = new int[]{7,9,5,4,2};
        idades[0] = 1; idades[1] = 2;
        //System.out.println(idades[1]);

        for(int i = 0; i<num.length;i++){
            System.out.println(num[i]);
        }
        System.out.println("_________________________");
        for(int n : num){//foreach
            System.out.println(n);
        }
    }
}
