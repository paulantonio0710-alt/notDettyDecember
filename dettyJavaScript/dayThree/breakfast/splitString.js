const prompt = require("prompt-sync")();
function splitString(words){
    let wordHold = "";
    const myArray = new Array();
    for(let index = 0; index < words.length; index++){
        if(words.charAt(index) == " "){
            myArray.push(wordHold);
            wordHold = "";
        }else{
            wordHold += words.charAt(index);
        }
    }
    myArray.push(wordHold);
    return myArray;
}
userInput = prompt("Enter a sentence: ");
console.log(`${splitString(userInput)}`);
