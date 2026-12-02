def wage_check(deliveries):
    percent = deliveries / 100 * 100
    amount = 0
    if(percent < 50):
        amount = 160
    elif(50 <= percent <= 59):
        amount = 200
    elif(60 <= percent <= 69):
        amount = 250
    else:
        amount = 500
    total = percent * amount + 5000
    return total


delivery = int(input("Enter total number of deliveries: "))
wage = wage_check(delivery)
print(f'Wage for {delivery} deliveries is {wage:,}.')
