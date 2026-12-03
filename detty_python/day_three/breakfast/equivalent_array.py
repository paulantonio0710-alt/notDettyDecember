def array_converter(numbers):
    index = 0 
    new_list = list(range(len(numbers)))  
    for count in numbers:
        if(count % 2 == 0):
            new_list[index] = True
        else:
            new_list[index] = False
        index += 1
    return new_list

my_list = [1, 2, 3, 4, 5, 6, 7, 8, 9]

print(f'{array_converter(my_list)}')
print(f'{my_list}')
