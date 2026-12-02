pizza_slice = 0
guests = int(input('How many guests are you serving: '))
print("Which pizza do you prefer to buy?\n1.Sapa Size\n2. Small Money\n3. Big Boys\n4.Odogwu")
pizza_type = int(input('Choose from the available options above: '))
price = 0
remaining_slices = 0
number_of_boxes = 1
status = False
match pizza_type:
    case 1:
        price = 2500
        pizza_slice = 4
        while(pizza_slice < guests):
            pizza_slice += 4
            number_of_boxes += 1
        
        remaining_slices = pizza_slice - guests
    case 2:
        price = 2900
        pizza_slice = 6
        while(pizza_slice < guests):
            pizza_slice += 6
            number_of_boxes += 1
        
        remaining_slices = pizza_slice - guests
    case 3:
        price = 4000
        pizza_slice = 8
        while(pizza_slice < guests):
            pizza_slice += 8
            number_of_boxes += 1
        
        remaining_slices = pizza_slice - guests
    case 4:
        price = 5200
        pizza_slice = 12
        while(pizza_slice < guests):
            pizza_slice += 12
            number_of_boxes += 1
        
        remaining_slices = pizza_slice - guests
    case _:
        print('Invalid Option!')
        status = true;

if(status):
    print('Try again')
else:
    print(f'Number of boxes to buy is {number_of_boxes}.\nNumber of slices remaining after serving is {remaining_slices}.\nPrice: {price * number_of_boxes}')
    
        

