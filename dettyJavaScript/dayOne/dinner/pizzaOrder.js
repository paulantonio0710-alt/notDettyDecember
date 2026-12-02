const prompt = require("prompt-sync")();
let pizzaSlice = 0;
let guests = Number(prompt("How many guests are you serving: "));
console.log("Which pizza do you prefer to buy?\n1.Sapa Size\n2. Small Money\n3. Big Boys\n4.Odogwu");
let pizzaType = Number(prompt("Choose from the available options above: "));
let price = 0;
let remainingSlices = 0;
let numberOfBoxes = 1;
let status = false
switch(pizzaType){
    case 1:
        price = 2500;
        pizzaSlice = 4;
        while(pizzaSlice < guests){
            pizzaSlice += 4;
            numberOfBoxes++;
        }
        remainingSlices = pizzaSlice - guests;
        break;
    case 2:
        price = 2900;
        pizzaSlice = 6;
        while(pizzaSlice < guests){
            pizzaSlice += 6;
            numberOfBoxes++;
        }
        remainingSlices = pizzaSlice - guests;
        break;
    case 3:
        price = 4000;
        pizzaSlice = 8;
        while(pizzaSlice < guests){
            pizzaSlice += 8;
            numberOfBoxes++;
        }
        remainingSlices = pizzaSlice - guests;
        break;
    case 4:
        price = 5200;
        pizzaSlice = 12;
        while(pizzaSlice < guests){
            pizzaSlice += 12;
            numberOfBoxes++;
        }
        remainingSlices = pizzaSlice - guests;
        break;
    default:
        console.log(`Invalid Option!`);
        status = true;
        
}

if(status){
    console.log(`Try again`);
}else{
    console.log(`Number of boxes to buy is ${numberOfBoxes}.\nNumber of slices remaining after serving is ${remainingSlices}.\nPrice: ${price * numberOfBoxes}`);
    
}

