function secondLargest(array){
    let count = 0;
        for(; count < array.length; count++){
           let maximum = array[count]; 
           for(let index = count; index < array.length; index++){
                if(array[index] > maximum && array[index] != array[count - 1]){
                    maximum = array[index];
                    let temp = array[count];
                    array[count] = array[index];
                    array[index] = temp;
                }
            }
        }
        return(array[1]); 
}
const myNumbers = [2, 3, 5, 47, 76.4, 76.3, 3];
console.log(`Second largest number in ${myNumbers} is ${secondLargest(myNumbers)}`);
