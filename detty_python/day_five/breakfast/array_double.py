def double_array(numbers):
    index = len(numbers)
    count = 0
    new_index = len(numbers) * 2
    while(index != new_index):
        numbers.append(numbers[count] * 2)
        index += 1
        count += 1
    return numbers

print(f"{double_array([4, 5, 8])}")
