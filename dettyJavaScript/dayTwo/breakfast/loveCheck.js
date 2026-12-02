const prompt = require("prompt-sync")();
function inLoveOrNot(petalOne, petalTwo){
    let loveCheck = false;    
    if(petalOne % 2 == 0 && petalTwo % 2 == 0 || petalOne % 2 != 0 && petalTwo % 2 != 0){
            loveCheck = true;        
    }
    return loveCheck;
}
console.log("Timmy and Sarah think they are in love.\nAre they really in love?\nLet's find out.");
let timmyPetal = Number(prompt("Enter the number of petals on Timmy's flower: "));
console.log("Nice");
let sarahPetal = Number(prompt("Enter the number of petals on Sarah's flower: "));

if(inLoveOrNot(timmyPetal, sarahPetal)){
    console.log("They are in love!");
} else{
    console.log("Haa no oo, they are not in love.");
}

