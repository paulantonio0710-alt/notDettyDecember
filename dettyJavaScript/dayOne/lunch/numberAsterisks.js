const prompt = require("prompt-sync")();
let list = [];
let outputList = [];

let number = Number(prompt("Enter number(22 to end): "));
while(number != 22){
    if(number <= 1 || number >= 15){
        console.log("Invalid Input!");
    }else{
        list.push(number);
    }
    number = Number(prompt("Enter number(22 to end): "));
}

for(let index = 0; index < list.length; index++){
    let star = "";    
    for(let count = 0; count < list[index]; count++){
        star += "*";
    }
    console.log(`${list[index]} -> ${star}`);
}
