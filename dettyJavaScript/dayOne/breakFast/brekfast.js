const prompt = require("prompt-sync")();
function toUpperCase(word){
    newWord = word.toUpperCase();
    return newWord
}
word = prompt("Enter a word or sentence: ");
console.log(toUpperCase(word));
