public class Fibonacci{
    public static void main(String[] args){
        int[] fibNumbers = new int[100];
        int fibFirstDigit = 1;
        int fibSecondDigit = 1;
        for(int count = 0; count <= 11;count++){
            if(count <= 2){
                System.out.printf("%d  ", fibFirstDigit);            
            }else{
                int fibThirdDigit = fibFirstDigit + fibSecondDigit;
                System.out.printf("%d  ", fibThirdDigit);
                fibFirstDigit = fibSecondDigit;                
                fibSecondDigit = fibThirdDigit;
                
            }
        }
    }
}
