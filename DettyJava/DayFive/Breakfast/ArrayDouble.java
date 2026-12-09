public class ArrayDouble{
    public static int[] lengthDouble(int[] numbers){
        int[] newArray = new int[numbers.length * 2];
        int count = 0;
        for(int index = 0; index < newArray.length; index++){
            if(index < numbers.length){
                newArray[index] = numbers[index];
            }
            else{
                newArray[index] = numbers[count] * 2;
                count++;
            }
        }
        return newArray;
    }

    public static void main(String[] args){
        int[] numbers = {4, 5, 8};
        for(int number : lengthDouble(numbers)){
            System.out.printf("%d ", number);
        }
        System.out.println();
    }
}
