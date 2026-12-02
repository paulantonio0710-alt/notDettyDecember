user_input = int(input('Enter number: '))
state = True
for count in range(2, user_input):
    if(user_input % count == 0):
        print(f'{user_input} is not a prime number.')
        state = False
        break;
if(state):
    for prime_numbers in range(2, user_input+1):
        prime_state = True
        for prime_check in range(2, prime_numbers):
            if (prime_numbers % prime_check == 0):
                prime_state = False
                break
        if(prime_state):
            print(prime_numbers, end=' ')
