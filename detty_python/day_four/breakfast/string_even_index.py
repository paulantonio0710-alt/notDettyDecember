word = input("Enter word: ")
count = 0
new_word = ""
for characters in word:
    if(count % 2 == 0):
        new_word += characters + " "
    count += 1

print(f"Characters at even index of {word} is {new_word}")
