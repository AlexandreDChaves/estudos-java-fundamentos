package Fundamentos;

public class IgualdadeJava {

    public static void main(String []args) {
        System.out.println("Ola"  == "ola");//compara o que esta alocado na memoria
        System.out.println("ola" == new String("ola"));//cria um novo espaço na memoria
        System.out.println("ola".equals(new String("ola")));///compara o conteudo
    }
}
