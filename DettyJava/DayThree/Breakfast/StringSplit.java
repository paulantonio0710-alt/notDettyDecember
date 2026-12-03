import java.util.Arrays;
public class StringSplit{
    public static String[] wordsSeparate(String word){
        String wordHold = "";
        int wordCount = 1;
        int index = 0;
        for(int count = 0; count < word.length(); count++){
             if(word.charAt(count) == 040){
                wordCount += 1;
            }       
        }
        String[] array = new String[wordCount];
        for(int count = 0; count < word.length(); count++){
            if(word.charAt(count) == 040){
                array[index] = wordHold;
                wordHold = "";
                index += 1;
            }else{
                wordHold += word.charAt(count);
            }
        }
        array[index] = wordHold;
        System.out.printf("%d %s%n",wordCount, wordHold);
        return array;
    }

    public static void main(String[] args){
        String word = "The Lord is good";
        System.out.println(Arrays.toString(wordsSeparate(word)));
    
    }
}
