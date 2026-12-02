import java.util.Scanner;
public class PrimeChecker{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        boolean status = true;        
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        for(int count = 2; count < number; count++){
            if(number % count == 0){
                System.out.printf("%d is not a prime number.%n", number);
                status = false;
                break;
            }
        }

       if(status){
            for(int primeNumbers = 2; primeNumbers <= number; primeNumbers++){
                boolean primeState = true;                
                for(int primeCheck = 2; primeCheck < primeNumbers; primeCheck++){
                    if(primeNumbers % primeCheck == 0){
                       primeState = false;
                        break;          
                    }
                }
                if(primeState){
                    System.out.printf("%d  ", primeNumbers);
                }
            }
            System.out.println();
        }
        
    }
}
