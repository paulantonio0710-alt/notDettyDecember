import java.util.Scanner;
public class ArrayIndex{
    public static void main(String[] args){
        int[] array = {44, 55, 64, 75, 3, 3, 5, 465, 234, 34, 88, 2, 9897, 1000, 2453, 5634, 23};
        boolean state = true;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int userInput = input.nextInt();
        for(int count = 0; count < array.length; count++){
            if(array[count] == userInput){
                System.out.printf("%d ", count);
                state = false
            }
        }
        if(state){
            System.out.println(-1);
        }
        System.out.println();
    }
}
