import java.util.Arrays;
public class NegativeCount{
    public static int isNegative(int[] array){
        int count = 0;
        for(int index = 0; index < array.length; index++){
            if(array[index] < 0){
                count++;            
            }        
        }
        return count;
    }

    public static void main(String[] args){
        int[] numbers = {2, -1, -8, 78, -45, -98, 23, 65, 76};
        int negativeCount = isNegative(numbers);
        System.out.printf("The total number of negative numbers in %s is %d.%n", Arrays.toString(numbers), negativeCount);
    }
}
