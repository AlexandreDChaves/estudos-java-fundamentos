package Fundamentos;

import java.util.Scanner;

public class DiasVividos {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite sua idade: ");
        int idade = scanner.nextInt();

        final int diasporano = 365;
        final int horaspordia = 24;
        final int minutosporhora = 60;
        final int segundosporminuto = 60;

        long dias = (long) idade * diasporano;
        long horas = dias * horaspordia;
        long minutos = horas * minutosporhora;
        long segundos = minutos * segundosporminuto;

        System.out.println("\nCom base na sua idade, vc já viveu: ");
        System.out.println(" " + dias + " dias");
        System.out.println(" " + horas + " horas");
        System.out.println(" " + minutos + " minutos");
        System.out.println(" " + segundos + " segundos");

        scanner.close();
    }
}
