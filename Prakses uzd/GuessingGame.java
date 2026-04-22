import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        String secret = "";
        while (secret.length() < 4) {
            int digit = random.nextInt(10);
            String digitText = String.valueOf(digit);
            
            if (!secret.contains(digitText)) {
                secret = secret + digitText;
            }
        }
        
        int tries = 8;
        boolean win = false;
        
        System.out.println("This is my guessing game, enter 4 numbers and see if u guessed right");
        System.out.println("M: right number wrong place, P: right number right place");


        for (int i = 0; i < tries; i++) {
            System.out.print("Guess: ");
            String guess = scanner.nextLine();
            
            if (guess.length() != 4) {
                System.out.println("Enter 4 digits.");
                i--;
            } else {
                int m = 0;
                int p = 0;
                
                for (int j = 0; j < 4; j++) {
                    if (guess.charAt(j) == secret.charAt(j)) {
                        p++;
                    } else if (secret.indexOf(guess.charAt(j)) != -1) {
                        m++;
                    }
                }
                
                System.out.println("M:" + m + "; P:" + p);
                
                if (p == 4) {
                    System.out.println("You win!");
                    win = true;
                    break;
                }
            }
        }
        
        if (win == false) {
            System.out.println("You lost!");
            System.out.println("Secret was: " + secret);
        }
        
        scanner.close();
    }
}