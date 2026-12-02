def love_check(number_one, number_two):
    state = False
    if(number_one % 2 == 0 and number_two % 2 == 0 or number_one % 2 != 0 and number_two % 2 != 0):
        state = True
    return state


print('Timmy and Sarah think they are in love.\ncdLet us find out.')
petal_one = int(input('Enter the number of petals on Timmy\'s flower: '))
petal_two = int(input('Enter the number of petals on sarah\'s flower: '))

if(love_check(petal_one, petal_two)):
    print("They are in love!")
else:
    print('They are not in love')
