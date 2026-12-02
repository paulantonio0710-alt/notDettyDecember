import java.util.Scanner;
public class AsterisksOfNumbers2{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        String numberStore = "";
        while(number != 22){
            if(number <= 1 || number >= 15){
                System.out.println("Invalid Input!");
            }
            else{
                numberStore += number + ": ";
                for(int count = 0; count < number; count++){
                    numberStore += "*";
                }
                numberStore += "\n";
            }
            System.out.print("Enter a number: ");
            number = input.nextInt();
        }
        System.out.println(numberStore);
    }
}
