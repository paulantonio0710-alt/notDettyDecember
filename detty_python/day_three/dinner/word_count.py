word = input('Enter sentence: ')
saved_word = ''
count = 0
for character in word:
    if(character == " "):
        if(len(saved_word ) > 5):
            count += 1
        saved_word = ''
    else:
        saved_word += character

if(len(saved_word ) > 5):
   count += 1
print(f'The number of words with over 5 letters in "{word}" is {count}')
