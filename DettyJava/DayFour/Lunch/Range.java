public class Range{
    public static void main(String[] args){
        int[] array = {9, 7, 6, 8, 5, 4, 0, 2, 5, 7, -1};
        int largest = array[0];
        int smallest = array[0];
        for(int index = 0; index < array.length; index++){
            if(array[index] > largest){
                largest = array[index];
            }
            if(array[index] < smallest){
                smallest = array[index];
            }
        }

        System.out.printf("Range is %d - %d = %d", largest, smallest, largest - smallest);
    }
}
