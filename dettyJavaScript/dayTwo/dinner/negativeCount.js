function isNegative(numbers){
     let count = 0;
     for(let index = 0; index < array.length; index++){
         if(array[index] < 0){
             count++;            
         }        
     }
     return count;
 }
const array = [1, -1, -2, -45, 7, -8, -9];
console.log(isNegative(array));
