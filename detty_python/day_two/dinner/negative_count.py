def count_negative(numbers):
    count = 0
    for number in numbers:
        if(number < 0):
            count += 1

    return count


my_list = [2, -3, -4, -8, 23, -35]
print(f'total number of negative numbers in {my_list} is {count_negative(my_list)}')

