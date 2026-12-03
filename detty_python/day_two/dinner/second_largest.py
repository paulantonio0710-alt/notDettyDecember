def second_largest(numbers):
    for count in range(len(numbers)):
        maximum = numbers[count]
        for number in numbers:
            if(number > maximum and number != numbers[count - 1]):
                maximum = number
                temp = numbers[count]
                numbers[count] = number
                number = temp
    return numbers[2]

my_list = [4, 9, 8, 5, 4, 6, 3, 7, 2]
print(f'second largest is {second_largest(my_list)}')
