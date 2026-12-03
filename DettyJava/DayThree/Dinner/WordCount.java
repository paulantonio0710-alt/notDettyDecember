public class WordCount{
    public static void main(String[] args){
        String word = "Today is Thursday the third of December.";
        String container = "";
        int number = 0;
        for(int count = 0; count < word.length(); count++){
            if(word.charAt(count) == 040){
                if(container.length() > 5){
                    number += 1;
                }
                container = "";
            }else{
                container += word.charAt(count);
            }
        }
        if(container.length() > 5){
                    number += 1;
        }
        System.out.printf("The number of words with more than 5 letters in \"%s\" is %d.%n", word, number);
    }
}
