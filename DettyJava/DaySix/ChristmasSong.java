public class ChristmasSong{
  public static String dayCheck(int day){
    String[] dayArray = {"first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth", "eleventh", "twelfth"};
    return dayArray[day - 1];
  }
  public static String giftCheck(int day){
    switch(day){
      case 1 -> { return "A patridge in a pear tree";}
      case 2 -> { return "Two turtle doves";}
      case 3 -> { return "Three French hens";}
      case 4 -> { return "Four calling birds";}
      case 5 -> { return "Fiiiiiveeeeee golden riiiiings!!!!";}
      case 6 -> { return "Six geese a-laying";}
      case 7 -> { return "Seven swans a-swimming";}
      case 8 -> { return "Eight maids a-milking";}
      case 9 -> { return "Nine ladies dancing";}
      case 10 -> { return "Ten lords a-leaping";}
      case 11 -> { return "Eleven pipers piping";}
      case 12 -> { return "Twelve drummers drumming";}
      default -> {return "";}
    }
  }
  public static void main(String[] args){
  
    for(int days = 1; days <= 12; days++){
      System.out.printf("On the %s day of Christmas my true love sent to me, %n", dayCheck(days));
      for(int songDay = days; songDay >= 1; songDay--){
        if(songDay == 1){
          System.out.printf("%s.%n", giftCheck(songDay));
        }else{
          System.out.printf("%s, %n", giftCheck(songDay));
        }
      }
      System.out.println("\n");
    }
  }
}
