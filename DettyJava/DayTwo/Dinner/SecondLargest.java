public class SecondLargest{
    public static int secondLargest(int[] array){  
        int count = 0;
        for(; count < array.length; count++){
           int maximum = array[count]; 
           for(int index = count; index < array.length; index++){
                if(array[index] > maximum && array[index] != array[count - 1]){
                    maximum = array[index];
                    int temp = array[count];
                    array[count] = array[index];
                    array[index] = temp;
                }
            }
        }
        return(array[1]);
    }


    public static double secondLargest(double[] array){  
        int count = 0;
        for(; count < array.length; count++){
           double maximum = array[count]; 
           for(int index = count; index < array.length; index++){
                if(array[index] > maximum && array[index] != array[count - 1]){
                    maximum = array[index];
                    double temp = array[count];
                    array[count] = array[index];
                    array[index] = temp;
                }
            }
        }
        return(array[1]);
    }

    public static long secondLargest(long[] array){  
        int count = 0;
        for(; count < array.length; count++){
           long maximum = array[count]; 
           for(int index = count; index < array.length; index++){
                if(array[index] > maximum && array[index] != array[count - 1]){
                    maximum = array[index];
                    long temp = array[count];
                    array[count] = array[index];
                    array[index] = temp;
                }
            }
        }
        return(array[1]);
    }

    public static short secondLargest(short[] array){  
        int count = 0;
        for(; count < array.length; count++){
           short maximum = array[count]; 
           for(int index = count; index < array.length; index++){
                if(array[index] > maximum && array[index] != array[count - 1]){
                    maximum = array[index];
                    short temp = array[count];
                    array[count] = array[index];
                    array[index] = temp;
                }
            }
        }
        return(array[1]);
    }


    public static void main(String[] args){
        double[] numbers = {10.2, 8, 10.1, 10, 8.7, 3, 10, 10};
        double second = secondLargest(numbers);
        System.out.println(second);
    }
}
