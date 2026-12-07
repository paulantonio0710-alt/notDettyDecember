public class ArrayMerge{
    public static void main(String[] args){
        int[] array1 = {1, 3, 5, 7, 9};
        int[] array2 = {2, 4, 6, 8, 10};
        int[] mergedArray = arrayMerge(array1, array2);
        for(int number : mergedArray){
            System.out.printf("%d  ", number);
        }
        System.out.println();
    }
    public static int[] arraySort(int[] array){
        for(int index = 0; index < array.length; index++){
            int smallest = array[index];
            for(int count = index; count < array.length; count++){
                if(array[count] < smallest){
                    smallest = array[count];
                    int temp = array[index];
                    array[index] = smallest;
                    array[count] = temp;
                }
            }
        }
        return array;
        
    }

    public static int[] arrayMerge(int[] array1, int[] array2){
        int[] newArray = new int[array1.length + array2.length];
        array1 = arraySort(array1);
        array2 = arraySort(array2);
        int count = 0;
        for(int index = 0; index < newArray.length; index++){
            if(index < array1.length){
                newArray[index] = array1[index];
            }
            if(index >= array1.length){
                newArray[index] = array2[count];
                count++;
            }
        }
        return arraySort(newArray);
    }
}
