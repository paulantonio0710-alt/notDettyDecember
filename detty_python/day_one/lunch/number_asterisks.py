list = []
number = int(input('Enter number(22 to end): '))
while(number != 22):
    if(number <= 1 or number >= 15):
        print('Invalid Input!');
    else:
        list += [number]
    number = int(input('Enter number(22 to end): '))


for index in list:
    print(index, end="")
    for count in range(index):
        print("*", end="")
    print()
