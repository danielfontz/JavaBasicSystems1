package array1;

import java.util.Scanner;

public class Array1 {

    public static void main(String[] args) {
        Float[][] matriz1 = new Float[3][3];
        Scanner numInput = new Scanner(System.in);
        Float matrizSum = (float) 0;

        // Matriz INPUT
        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1.length; j++) {
                System.out.println("Type a value of matriz Line[" + i + "], Column[" + j + "]:");
                matriz1[i][j] = numInput.nextFloat();
            }
        }

        // Matriz PRINT
        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1.length; j++) {
                System.out.print("\t" + matriz1[i][j]);
            }
            System.out.println("\n");
        }

        // Matriz SUM
        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1.length; j++) {
                matrizSum = (matrizSum + matriz1[i][j]);
            }
        }
        System.out.println("The sum of all matriz is: " + matrizSum);
        matrizSum = (float) 0;

        // Line SUM
        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1.length; j++) {
                matrizSum = (matrizSum + matriz1[i][j]);
            }
            System.out.println("Matriz line [" + i + "] value: " + matrizSum);
            matrizSum = (float) 0;
        }

        //  Diagonal SUM
        for (int i = 0; i < matriz1.length; i++) {
            for (int j = 0; j < matriz1.length; j++) {
                if (i == j) {
                    matrizSum = (matrizSum + matriz1[i][j]);
                }
            }
        }
        System.out.println("The diagonal sum is: "+ matrizSum);
        matrizSum = (float) 0;

        // Column SUM
        for (int j = 0; j < matriz1.length; j++) {
            for (int i = 0; i < matriz1.length; i++) {
                matrizSum = (matrizSum + matriz1[i][j]);
            }
            System.out.println("Matriz column ["+j+"] value: " + matrizSum);
            matrizSum = (float) 0;
        }
    }

}