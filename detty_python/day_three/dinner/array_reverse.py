numbers = [9, 8, 7, 6, 5, 4, 3, 2, 1, 98]
reverse_count = len(numbers) - 1
count = 0
while(count <= reverse_count):
    temp = numbers[reverse_count]
    numbers[reverse_count] = numbers[count]
    numbers[count] = temp
    reverse_count -= 1
    count += 1

print(numbers)
