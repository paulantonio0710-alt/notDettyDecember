const prompt = require("prompt-sync")();
let balance = 1000;
console.log("Welcome to Semicolon ATM.\n1. Withdraw\n2. Deposit\n3. Check balance\n");
userInput = Number(prompt(" Enter from option 1 - 3 below to access our services(or 0 to exit): "));
while(userInput != 0){
   switch(userInput){
       case 1 : {
           let withdrawal = Number(prompt("Enter withdrawal amount: "));
            if(withdrawal <= balance){
                balance -= withdrawal;
                console.log(`Withdrawal of ${withdrawal} is successful. Balance is ${balance}.`);
                userInput = Number(prompt("Enter 9 to return or 0 to terminate the program."));
            }else{
                 console.log(`Withdrawal of ${withdrawal} exceeds balance of ${balance}.`);
                 userInput = Number(prompt("Enter 9 to return or 0 to terminate the program."));
            }
        }
        case 3 : {
             console.log(`Balance is ${balance}`);
             userInput = Number(prompt("Enter 9 to return or 0 to terminate the program."));
         }
         case 2 : {
             let deposit = Number(prompt("Enter amount to deposit: "));
             if(deposit > 0 && deposit < 50000000){
                 balance += deposit;
                 console.log(`Deposit of ${deposit} is successful. Balance is ${balance}`);
                 userInput = Number(prompt("Enter 9 to return or 0 to terminate the program."));
               }else{
                   console.log(`Deposit of ${deposit} cannot be made. Contact customer service for further assistance.`);
                   userInput = Number(prompt("Enter 9 to return or 0 to terminate the program."));
               }
          }
          default : {
               console.log("Welcome to Semicolon ATM.\n1. Withdraw\n2. Deposit\n3. Check balance\n");
               userInput = Number(prompt(" Enter from option 1 - 3 below to access our services(or 0 to exit): "));
          }
     }
}
console.log("Thanks for banking with us!");
