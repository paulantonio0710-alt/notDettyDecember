import random as randy
number = randy.randrange(1, 1001);
user_input = int(input('Guess my number from 1 to 1000: '))
count = 1
while(user_input != number):
    if(user_input < number):
        print('Too low. Try again.')
    else:
        print('Too high. Try again.')
    user_input = int(input('Guess my number from 1 to 1000: '))
    count += 1


print(f'Congratulations! You guessed right. It took you {count} tries.')
