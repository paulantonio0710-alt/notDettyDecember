my_list = [1, 2, 3, 4, 5, 6, 7, 8, 9, 34, 34]
state = True
index = 0
number = int(input("Enter number: "))
for count in my_list:
    if(number == count):
        print(f'{number} can be found in index {index}.')
        state = False
    index += 1

if(state):
    print(-1)
