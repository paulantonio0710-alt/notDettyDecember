import java.util.Scanner;
public class CreditCardValidator{
    public static boolean cardValidator(long number){
        long savedNumber  = number;
        int position = 0;
        int evenSum = 0;
        int oddSum = 0;
        for(; number > 0; number/=10){
            position++;
            if(position % 2 == 0){
               long digit = (number % 10) * 2;
                if(digit > 9){
                    long digitSum = (digit / 10) + (digit % 10);
                    digit = digitSum;
                }
                evenSum += digit;
            }else{
                long digit = (number % 10);
                oddSum += digit;
            }
        }
        int newSum = evenSum + oddSum;
        if(newSum % 10 == 0){
            return true;
        }else{
            return false;
        }
    }
    
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter credit card number: ");
        long number = input.nextLong();
        cardValidator(number);
        if(cardValidator(number)){
            System.out.printf("Card Type:  %s%n", cardType(number));
            System.out.printf("Card Number:  %d%n", number);
            System.out.printf("Card Digit Length:   %d%n", digitLength(number));
            System.out.printf("Card Validity Status:   Valid");
        }
        else{
             System.out.printf("%d is not valid %n", number);
             System.out.printf("Card Type:  %s%n", cardType(number));
             System.out.printf("Card Number:  %d%n", number);
             System.out.printf("Card Digit Length:   %d%n", digitLength(number));
        }{}
    }

    public static int digitLength(long number){
        int length = 0;
        for(; number > 0; number/=10){
            length++;
        }
        return length;
    }
    
    public static String cardType(long number){
        String status = "";
        if(cardValidator(number)){
            while(number > 100){
                number /= 10;
            }
            if(number == 37){
                status = "AMERICAN EXPRESS";
            }
            else if(number / 10 == 4){
                status = "VISA";
            }
            else if(number / 1375434660 == 5){
                status = "MASTERCARD";
            }
            else if(number / 10 == 6){
                status = "DISCOVER";
            }
        }
        else{
            status = "INVALID";
        }
        return status;
            
    }

}










































