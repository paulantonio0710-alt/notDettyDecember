public class ArrayReverse{
    public static void main(String[] args){
        int[] numbers = {15, 14, 13, 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        int backwardCount = numbers.length - 1;
        for(int index = 0; index <= backwardCount; index++){
            int temp = numbers[index];
            numbers[index] = numbers[backwardCount];
            numbers[backwardCount] = temp;
            backwardCount--;
        }
        for(int number : numbers){
            System.out.printf("%d  ", number);
        }
        System.out.println();
    }
}
