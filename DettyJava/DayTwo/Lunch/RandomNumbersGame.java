import java.util.Scanner;
import java.security.SecureRandom;
public class RandomNumbersGame{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        SecureRandom randy = new SecureRandom();
        
        int randomNumber = 1 + randy.nextInt(1000); 
        System.out.print("Guess my number from 1 to 1000: ");
        int number = input.nextInt();
        int count = 1;
        while(number != randomNumber){
            count += 1;            
            if(number < randomNumber){
                System.out.println("Too low. Have another go.");
            }
            else if(number > randomNumber){
                System.out.println("Too high. Have another go.");
            }
            System.out.println("Guess my number from 1 to 1000: ");
            number = input.nextInt();
        }
        System.out.printf("Congratulations! You guessed the right number.%nIt took you %d tries.%n", count);
    }
} d
