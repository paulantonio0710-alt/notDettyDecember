const prompt = require("prompt-sync")();
let word = prompt("Enter word: ");
let evenIndex = "";
for(let index = 0; index < word.length; index++){
    if(index % 2 == 0){
        evenIndex += word.charAt(index) + " ";
    }
}
console.log(`Characters in even index of ${word} are ${evenIndex}.`)
