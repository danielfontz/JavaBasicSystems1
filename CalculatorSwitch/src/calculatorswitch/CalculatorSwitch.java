package calculatorswitch;
import java.util.Scanner;

public class CalculatorSwitch {

    public static void main(String[] args) {
        int calcOpt;
        Scanner calcInput=new Scanner(System.in);
        
        do {
            System.out.println("\n*********************************************************************************************************************************************");
            System.out.println("\t\tCalculator ");
            System.out.println("\t1.Addition ");
            System.out.println("\t2.Subtraction");
            System.out.println("\t3.Multiplication ");
            System.out.println("\t4.Division ");
            System.out.println("\t0.End ");
            System.out.printf("*********************************************************************************************************************************************%n");
            System.out.println("\nInsert an option: ");
            calcOpt = calcInput.nextInt();
            
            double num1, num2, result;
            switch (calcOpt) {
                
                case 1:
                    System.out.println("\tCalculator > Addition ");
                    System.out.println("\t\t__ + 0 ");
                    num1 = calcInput.nextFloat();
                    System.out.println("\t\t" + num1 + " + __ ");
                    num2 = calcInput.nextFloat();
                    result = num1 + num2;
                    System.out.println("   Result: " + num1 + " + " + num2 + " = " + result);
                break;
                case 2:
                    System.out.println("\tCalculator > Subtraction ");
                    System.out.println("\t\t__ - 0 ");
                    num1 = calcInput.nextFloat();
                    System.out.println("\t\t" + num1 + " - __ ");
                    num2 = calcInput.nextFloat();
                    result = num1 - num2;
                    System.out.println("   Result: " + num1 + " - " + num2 + " = " + result);
                break;
                case 3:
                    System.out.println("\tCalculator > Multiplication ");
                    System.out.println("\t\t__ * 0 ");
                    num1 = calcInput.nextFloat();
                    System.out.println("\t\t" + num1 + " * __ ");
                    num2 = calcInput.nextFloat();
                    result = num1 * num2;
                    System.out.println("   Result: " + num1 + " * " + num2 + " = " + result);
                break;
                case 4:
                    System.out.println("\tCalculator > Division ");
                    System.out.println("\t\t__ / 0 ");
                    num1 = calcInput.nextFloat();
                    System.out.println("\t\t" + num1 + " / __ ");
                    num2 = calcInput.nextFloat();
                    if(num2 == 0){
                        System.out.println("Error: Ist'n possible to divide with zero.");
                    }else{
                        result = num1 / num2;
                    System.out.println("   Result: " + num1 + " / " + num2 + " = " + result);
                    }
                break;
            }       
        } while(calcOpt != 0);
        System.out.println("Program finished!");
        System.out.printf("*********************************************************************************************************************************************%n");
    }
}
