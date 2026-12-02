const prompt = require("prompt-sync")();
function wageCheck(deliveries) {
    let percent = deliveries / 100 * 100;
    let parcelAmount = 0;
    if(percent < 50){
        parcelAmount = 160;
    }else if(percent >= 50 && percent <= 59){
        parcelAmount = 200;    
    }else if(percent >= 60 && percent <= 69){
        parcelAmount = 250;
    }else{
        parcelAmount = 500;    
    }
    let total = percent * parcelAmount + 5000;
    return total;
} 

let wages = Number(prompt("Enter number of deliveries: "))
let pay = wageCheck(wages);
console.log(`Wages for ${wages} deliveries is ${pay}.`);
