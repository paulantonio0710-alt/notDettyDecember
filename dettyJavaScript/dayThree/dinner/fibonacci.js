let fibFirstDigit = 1;
let fibSecondDigit = 1;
for(let count = 0; count <= 11;count++){
    if(count <= 2){
        console.log(fibFirstDigit);            
    }else{
        let fibThirdDigit = fibFirstDigit + fibSecondDigit;
        console.log(fibThirdDigit);
        fibFirstDigit = fibSecondDigit;                
        fibSecondDigit = fibThirdDigit;
                
    }
}
