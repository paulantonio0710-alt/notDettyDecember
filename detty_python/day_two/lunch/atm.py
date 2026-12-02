balance = 1000
print("Welcome to Semicolon ATM.\n1. Withdraw\n2. Deposit\n3. Check balance\n")
user_input = int(input("Enter from option 1 - 3 below to access our services(or 0 to exit): "))
while(user_input != 0):
    match user_input:
        case 1:
            withdrawal = int(input("Enter withdrawal amount: "))
            if(withdrawal <= balance):
                balance -= withdrawal
                print(f"Withdrawal of {withdrawal} was successful. Balance is {balance}.")
                user_input = int(input("Enter 9 to return or 0 to terminate session: "))
            else:
                print(f"Wihtdrawal of {withdrawal} exceeds balance of {balance}. Transaction cancelled.")
                user_input = int(input("Enter 9 to return or 0 to terminate session: "))
        case 2:
            deposit = int(input("Enter deposit amount: "))
            if(deposit > 0):
                balance += deposit
                print(f"Deposit of {deposit} successful. Balance is {balance}.")
                user_input = int(input("Enter 9 to return or 0 to terminate session: "))
            else:
                print(f"Deposit of {deposit} could not be initiated. Transaction cancelled.")
                user_input = int(input("Enter 9 to return or 0 to terminate session: "))
        case 3:
            print(f"Balance is {balance}")
            user_input = int(input("Enter 9 to return or 0 to terminate session: "))
        case _:
            print("Welcome to Semicolon ATM.\n1. Withdraw\n2. Deposit\n3. Check balance\n")
            user_input = int(input("Enter from option 1 - 3 below to access our services(or 0 to exit): "))

print("Thanks for banking with us. Hope to see you next time!")
