import java.util.Scanner;
public class StringEvenIndex{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter word: ");
        String word = input.next();
        String wordIndex = "";
        for(int index = 0; index < word.length(); index++){
            if(index % 2 == 0){
                wordIndex += word.charAt(index) + " ";
            }
        }
        System.out.printf("Characters at even index in \"%s\" is %s.%n", word, wordIndex);
    }
}
