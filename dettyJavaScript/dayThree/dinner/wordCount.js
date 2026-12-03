const prompt = require("prompt-sync")()
let word = prompt("Enter a sentence: ");
let savedWord = ""
let wordCount = 0;
for(let count = 0; count < word.length; count++){
    if(word.charAt(count) == " "){
        if(savedWord.length > 5){
            wordCount += 1;
        }
        savedWord = "";
    }
    else{
        savedWord += word.charAt(count);
    }

}
if(savedWord.length > 5){
    wordCount += 1;
}
console.log(`The number of words with letters greater than 5 in "${word}" is ${wordCount}`);
