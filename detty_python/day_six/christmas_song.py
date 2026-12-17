def song_complete(day):
    days = ["first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth", "eleventh", "twelfth"]
    gift = ''
    match day:
        case 1:
            gift = "A patridge in a pear tree"
        case 2:
            gift = "Two turtle doves"
        case 3:
            gift = "Three French hens"
        case 4:
            gift = "Four calling birds"
        case 5:
            gift = "Fiiiiiveeeeee golden riiiiings!!!!"
        case 6:
            gift = "Six geese a-laying"
        case 7:
            gift = "Seven swans a-swimming"
        case 8:
            gift = "Eight maids a-milking"
        case 9:
            gift = "Nine ladies dancing"
        case 10:
            gift = "Ten lords a-leaping"
        case 11:
            gift = "Eleven pipers piping"
        case 12:
            gift = "Twelve drummers drumming"
    return days[day - 1], gift
    
for days in range(1, 13):
    a, b = song_complete(days)
    print(f'On the {a} day of Christmas, my true love sent to me, ')
    for gifts in range(days, 0, -1):
        a, b = song_complete(gifts)
        if(gifts == 1):
            print(f'{b}.\n\n')
        else:
            print(f'{b},')
        
