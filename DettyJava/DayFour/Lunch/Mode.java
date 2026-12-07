public class Mode{
    public static void main(String[] args){
        int[] array = {2, 3, 4, 5, 6, 7, 89, 3, 2, 8, 6, 8, 56, 46, 3, 4};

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
        largest = newArray[0];
        for(int index = 0; index < newArray.length; index++){
            if(newArray[index] > largest){
                largest = newArray[index];
                mode = index;
            }
        }
        System.out.printf("Mode is %d.%n", mode);
    }
}
