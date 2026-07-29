package Fundamentos;

public class ConversaoNumeroParaString {

    public static void main(String[] args) {

        int n1 = 12345;
        String s1 = n1 + "";
        System.out.println(s1);
        Integer n2 = 1234;
        //String s2 = Integer.toString(n2);
        System.out.println(n2.toString());
    }
}
