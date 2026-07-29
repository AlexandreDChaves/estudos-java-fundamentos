package Fundamentos;

import java.util.ArrayList;
import java.util.List;

public class EstudoArrayList {
    public static void main(String[] args) {
        List<String> listaDeCompras = new ArrayList<>();
        listaDeCompras.add("limão");
        listaDeCompras.add("pâo");
        listaDeCompras.add("maionese");
        listaDeCompras.add(1, "arroz");



        String item = listaDeCompras.get(3);//verifica em qual index esta o elemento
        //System.out.println(item);
        listaDeCompras.remove(0);
        //item = listaDeCompras.get(listaDeCompras.size() - 1); // Sempre o último
        int tamanho = listaDeCompras.size();
        boolean contem = listaDeCompras.contains("arro");

        for(String item1 : listaDeCompras){
            System.out.println(item1);
        }
    }
}
