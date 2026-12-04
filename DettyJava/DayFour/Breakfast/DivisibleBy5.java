public class DivisibleBy5{
    public static void main(String[] args){
        int sum = 0;
        for(int count = 1; count <= 100; count++){
            if(count % 5 == 0){
                sum += count;
            }
        }
        System.out.println(sum);
    }
}
