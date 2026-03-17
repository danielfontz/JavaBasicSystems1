package vowelorconsonantdetec;
import java.util.Scanner;

public class VowelOrConsonantDetec {

    public static void main(String[] args) {
        Scanner keyInput = new Scanner(System.in);
        System.out.print("\t-- Vowel or Consonant Detector --\nInput any letter:\n");
        char letter = keyInput.next().toLowerCase().charAt(0); // Converts to LOWER CASE and Index char on 0
        
        if (letter <= '9'){ // A char or number???
            System.out.println("It's a number.");
        } else {
            switch (letter) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    System.out.println("The letter is Vowel.");
                break;
                default:
                    System.out.println("The letter is Consonant.");
            }
        }
    }
}
