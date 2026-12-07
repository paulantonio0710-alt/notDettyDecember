const numbers = [4976, 2098, 5467, 567, 750];
let largest = numbers[0];
let smallest = numbers[0];
for(let count = 0; count < numbers.length; count++){
    if(numbers[count] > largest){
        largest = numbers[count];
    }
    if(numbers[count] < smallest){
        smallest = numbers[count];
    }
}
console.log(`Range is ${largest} - ${smallest} = ${largest - smallest}`);
