package initarraysvalues;
import java.util.Scanner;

public class InitArraysValues {

    public static void main(String[] args) {
        float[] grade = new float[10];
        Scanner numInput = new Scanner(System.in);
        for (int i = 0; i < 10; i++) {
            System.out.printf("Type a array's value: grade[" +(i+1)+ "]: ");
            grade[i] = numInput.nextFloat();
        }
        
        System.out.printf("%8s%8s%n", "index", "Value"); // Column titles
        
        for (int i = 0; i < 10; i++)
            System.out.printf("%8d%8.2f%n", i, grade[i]);       
    }
    
}
