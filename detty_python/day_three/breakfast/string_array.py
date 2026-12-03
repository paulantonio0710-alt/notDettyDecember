def array_length(strings):
    new_list = []
    for count in strings:
        if(len(count) > 0):
            new_list.append(len(count)) 
        else: 
            continue
    return new_list

my_list = ["Paul", "Paulina", "Paulinest", "Taribo", "", "Antonio"]
print(f'{array_length(my_list)}')
            
