const numbers = [1, 1, 1, 9, 9, 9, 4, 4, 4, 3, 4, 3, 3, 3, 3, 3, 3, 9, 9, 9, 5, 5, 5, 5, 5, 5, 5];
let largest = numbers[0];
for(let index = 0; index < numbers.length; index++){
    if(numbers[index] > largest){
        largest = numbers[index];
    }
}
const newArray = new Array(largest + 1);
newArray.fill(0);
for(let index = 0; index < numbers.length; index++){
    ++newArray[numbers[index]];
}
let mode = 0;
let count = 0;
for(let index = 0; index < newArray.length; index++){
    if(newArray[index] > count){
        count = newArray[index];
        mode = index;
    }
    if(newArray[index + 1] == count){
        mode += `, ${index + 1}`;
    }
}
console.log(`Mode is ${mode}`);
