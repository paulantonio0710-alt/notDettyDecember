import java.util.Scanner;
public class LoveNwantiti{
    public static boolean inLoveOrNot(int petal, int secondPetal){
        boolean loveCheck = false;
        if(petal % 2 == 0 && secondPetal % 2 == 0 || petal % 2 != 0 && secondPetal % 2 != 0){
            loveCheck = true;        
        }
        return loveCheck;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Is Timmy and Sarah in love?\nLet's find out.\n");
        System.out.print("Enter the number of petals on Timmy's flower: ");
        int numberOne = input.nextInt();
        System.out.print("Enter the number of petals on Sarah's flower: ");
        int numberTwo = input.nextInt();

        if(inLoveOrNot(numberOne, numberTwo)){
            System.out.println("They are in love!");
        }else{
            System.out.println("Nah, it's probably just lust.");
        }
        
    }
}
