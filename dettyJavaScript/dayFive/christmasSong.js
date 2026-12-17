function dayCheck(day){
    const dayArray = ["first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth", "eleventh", "twelfth"];
    return dayArray[day - 1];
}
function giftCheck(day){
    switch(day){
      case 1 :  { return "A patridge in a pear tree";}
      case 2 :  { return "Two turtle doves";}
      case 3 :  { return "Three French hens";}
      case 4 :  { return "Four calling birds";}
      case 5 :  { return "Fiiiiiveeeeee golden riiiiings!!!!";}
      case 6 :  { return "Six geese a-laying";}
      case 7 :  { return "Seven swans a-swimming";}
      case 8 :  { return "Eight maids a-milking";}
      case 9 :  { return "Nine ladies dancing";}
      case 10 :  { return "Ten lords a-leaping";}
      case 11 :  { return "Eleven pipers piping";}
      case 12 :  { return "Twelve drummers drumming";}
      default :  {return "";}
    }
}
for(let dayCount = 1; dayCount <= 12; dayCount++){
    console.log(`On the ${dayCheck(dayCount)} day of Christmas, my true love sent to me, `);
    for(let giftType = dayCount; giftType >= 1; giftType--){
        if(giftType == 1){
            console.log(`${giftCheck(giftType)}.\n\n`);
        }else{
            console.log(`${giftCheck(giftType)},`);
        }
    }
}

