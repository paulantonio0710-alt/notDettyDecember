def words_array(words):
    new_array = []
    string = "" 
    for characters in words:      
        if characters == " ":
            new_array.append(string)
            string = ""
        else:
            string += characters
    new_array.append(string)    
    return new_array

user_input = input("Enter sentence: ")

print(f'{words_array(user_input)}')
    
