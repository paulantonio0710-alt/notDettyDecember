import java.util.Scanner;
public class ATM{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);        
        double balance = 1000;
        System.out.print("Welcome to Semicolon ATM.\n1. Withdraw\n2. Deposit\n3. Check balance\n Enter from option 1 - 3 below to access our services(or 0 to exit): ");
        int userInput = input.nextInt();
        while(userInput != 0){
            switch(userInput){
                case 1 -> {
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawal = input.nextDouble();
                    if(withdrawal <= balance){
                        balance -= withdrawal;
                        System.out.printf("Withdrawal of %.2f is successful. Balance is %.2f.%n", withdrawal, balance);
                        System.out.printf("Enter 9 to return or 0 to terminate the program.%n");
                        userInput = input.nextInt();
                    }else{
                        System.out.printf("Withdrawal of %.2f exceeds balance of %.2f.%n", withdrawal, balance);
                        System.out.printf("Enter 9 to return or 0 to terminate the program.%n");
                        userInput = input.nextInt();
                    }
                }
                case 3 -> {
                    System.out.printf("Balance is %.2f%n", balance);
                    System.out.printf("Enter 9 to return or 0 to terminate the program.%n");
                       userInput = input.nextInt();
                }
                case 2 -> {
                    System.out.print("Enter amount to deposit: ");
                    double deposit = input.nextDouble();
                    if(deposit > 0 && deposit < 50000000){
                        balance += deposit;
                        System.out.printf("Deposit of %.2f is successful. Balance is %.2f.%n", deposit, balance);
                        System.out.printf("Enter 9 to returnor 0 to terminate the program.%n");
                        userInput = input.nextInt();  
                    }else{
                         System.out.printf("Deposit of %.2f cannot be made. Contact customer service for further assistance.%n", deposit);
                         System.out.printf("Enter 9 to return or 0 to terminate the program.%n");
                         userInput = input.nextInt();
                    }
                }
                default -> {
                    System.out.print("Welcome to Semicolon ATM.\n1. Withdraw\n2. Deposit\n3. Check balance\n Enter from option 1 - 3 below to access our services(or 0 to exit): ");
                    userInput = input.nextInt();
                }
            }
        }
        System.out.println("Thanks for banking with us!");
        System.exit(0);
    }
}
