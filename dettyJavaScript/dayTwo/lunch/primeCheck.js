const prompt = require("prompt-sync")();
let status = true;        
let number = Number(prompt("Enter a number: "))
for(let count = 2; count < number; count++){
    if(number % count == 0){
        console.log(`${number} is not a prime number`);
        status = false;
        break;
    }
}
if(status){
   for(let primeNumbers = 2; primeNumbers <= number; primeNumbers++){
       let primeState = true;                
       for(let primeCheck = 2; primeCheck < primeNumbers; primeCheck++){
           if(primeNumbers % primeCheck == 0){
              primeState = false;
              break;          
            }
       }
       if(primeState){
          console.log(primeNumbers);
       }
    }
}
