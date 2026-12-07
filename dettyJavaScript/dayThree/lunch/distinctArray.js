const prompt = require("prompt-sync")();
function distinctArray(numbers){
    const array = new Array();
    let count = 0;
    for(let index = 0; index < numbers.length; index++){
        let smallest = numbers[index];
        for(let number = index; number < numbers.length; number++){
            if(numbers[number] < smallest){
                smallest = numbers[number];
                let temp = numbers[index];
                numbers[index] = numbers[number];
                numbers[number] = temp;            
            }
        }
        if(count == 0){
            array.push(smallest);
            count++;
        }
        else{
            if(smallest != array[count - 1]){
                array.push(smallest);
                count++;
            }
        }
    }
    return array;
}
const numbers = [2,1, 2, 5, 6, 5, 1, 8, 9, 5, 3];
console.log(distinctArray(numbers));
