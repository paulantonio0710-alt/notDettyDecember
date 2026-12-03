const numbers = [15, 14, 13, 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1];
let backwardCount = numbers.length - 1;
for(let index = 0; index <= backwardCount; index++){
    let temp = numbers[index];
    numbers[index] = numbers[backwardCount];
    numbers[backwardCount] = temp;
    backwardCount--;
}
console.log(numbers);
