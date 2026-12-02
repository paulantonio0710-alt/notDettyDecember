import java.util.Scanner;
public class PizzaWahala {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int sapaSize = 4;
        int smallMoney = 6;
        int bigBoys = 8;
        int odogwu = 12;
        
        System.out.print("How many guests are you having: ");
        int guests = input.nextInt();
        System.out.print("Which pizza do you prefer to buy?\n1.Sapa Size\n2. Small Money\n3. Big Boys\n4.Odogwu\nChoose from the available options above. ");
        int pizzaType = input.nextInt();
        
        int price = 0;        
        int remainingSlices = 0;
        int numberOfBoxes = 1;
        if(pizzaType == 1){
            price = 2500;
            int totalSlices = 4;
            while(sapaSize < guests){
               sapaSize += totalSlices;
                numberOfBoxes++;
            }
            remainingSlices = sapaSize - guests;
        }
        else if(pizzaType == 2){
            int totalSlices = 6;
            price = 2900;            
            while(smallMoney < guests) {
                smallMoney += totalSlices;
                numberOfBoxes++;    
            }
            remainingSlices = smallMoney - guests;
        }
        else if(pizzaType == 3){
            int totalSlices = 8;
            price = 4000;            
            while(bigBoys < guests){
                bigBoys += totalSlices;
                numberOfBoxes++;
            }
            remainingSlices = bigBoys - guests;
        }
        else if(pizzaType == 4){
            int totalSlices = 12;
            price = 5200;
            while(odogwu < guests){
                odogwu += totalSlices;
                numberOfBoxes++;
            }
            remainingSlices = odogwu - guests;
        }
        else{
            System.out.printf("Invalid Option%n");
            System.exit(0);
        }

        System.out.printf("Number of boxes to buy is %d.%n", numberOfBoxes);
        System.out.printf("Number of slices remaining after servng is %d.%n", remainingSlices);
        System.out.printf("Price: %,d.%n", price*numberOfBoxes);
    }
}
