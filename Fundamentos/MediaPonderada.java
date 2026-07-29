package Fundamentos;

import java.util.Scanner;

public class MediaPonderada {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        for(int i = 0; i<n; i++) {

            double notaA = input.nextDouble();
            double notaB = input.nextDouble();
            double notaC = input.nextDouble();

            int PesoNotaA = 2;
            int PesoNotaB = 3;
            int PesoNotaC = 5;

            double totalA = notaA * PesoNotaA;
            double totalB = notaB * PesoNotaB;
            double totalC = notaC * PesoNotaC;

            double somaPoduto = totalA + totalB + totalC;

            double mediaPonderada = somaPoduto / 10;

            System.out.printf("%.1f%n", mediaPonderada);

        }

        input.close();

    }
}
