import java.util.Scanner;
public class BackToSenderLogistics{
    public static int wageCheck(int deliveries){
            double deliveryPercentage = deliveries * 100 / 100;
            int amountPerParcel = 0;
            if(deliveryPercentage < 50){
                amountPerParcel = 160;
            }else if(deliveryPercentage >= 50 && deliveryPercentage <= 59){
                amountPerParcel = 200;
            }else if(deliveryPercentage >= 60 && deliveryPercentage <= 69){
                amountPerParcel = 250;
            }else{
                amountPerParcel = 500;
            }
            int total = deliveries * amountPerParcel + 5000;
            return total;
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of successful deliveries: ");
        int number = input.nextInt();
        int wages = wageCheck(number);
        System.out.printf("The total wage for %d deliveries is %,d naira.%n", number, wages);
    }
}
