package Fundamentos;

import javax.swing.*;

public class ConversaoStringParaNumero {

    public static void main(String[] args) {

        String valor1 = JOptionPane.showInputDialog("Digite um numero: ");
        String valor2 = JOptionPane.showInputDialog("Digite outro numero: ");

        int n1 = Integer.parseInt(valor1);
        int n2 = Integer.parseInt(valor2);
        int soma = n1 + n2;

        System.out.printf("%d + %d = %d", n1, n2, soma);
    }
}
