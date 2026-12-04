const prompt = require("prompt-sync")();
numbers = [1, 34, 56, 456, 345, 234, 87, 29, 22, 12, 32, 34, 34];
number = Number(prompt("Enter number: "));
let state = true;

for(let index = 0; index < numbers.length; index++){
    if(numbers[index] == number){
        console.log(`${number} can be found in index ${index}.`);
        state = false
    }
}
if(state){
console.log(-1);
}
