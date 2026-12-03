my_list = []
for count in range(11):
    if(count < 2):
        my_list.append(1)
    else:
        my_list.append(my_list[count - 1] + my_list[count - 2])


print(my_list)
