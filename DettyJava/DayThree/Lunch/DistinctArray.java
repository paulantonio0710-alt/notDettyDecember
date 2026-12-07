public class DistinctArray{
    public static void main(String[] args){
        int[] array = {2, 2, 5, 6, 7, 8, 6, 4, 8, 2, 8, 8, 9, 9, 9, 9, 9};
        int largest = array[0];
        int mode = 0;
        for(int index = 0; index < array.length; index++){
            if(array[index] > largest){
                largest = array[index];
            }
        }

        int[] newArray = new int[largest + 1];
        for(int index = 0; index < array.length; index++){
            ++newArray[array[index]];
        }
        for(int index = 0; index < newArray.length; index++){
            if(newArray[index] > 0){
                System.out.printf("%d  ", index);
            }
        }
        System.out.println();

    }
}
