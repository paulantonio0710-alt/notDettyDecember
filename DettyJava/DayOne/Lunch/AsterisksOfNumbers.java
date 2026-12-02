import java.util.Scanner;
public class AsterisksOfNumbers{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int number = input.nextInt();
        int[] array = new int[13];
        while(number != 22){
            if(number <= 1 || number >= 15){
                System.out.println("Invalid Input!");
            }
            else{
                ++array[number - 2];
            }
            System.out.print("Enter Number: ");
            number = input.nextInt();
        }
        for(int count = 0; count < array.length; count++){
            int multiple = array[count] * (count + 2);
            while(multiple != 0){
                System.out.print(count + 2);                
                for(int index = 0; index < count + 2; index++){
                    System.out.print("*");
                }
                multiple -= count + 2;
                System.out.println();
            }
        }
    }
}

