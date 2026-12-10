class Solution {
    public boolean lemonadeChange(int[] bills) {
        
        int fives = 0;
        int tens = 0;
        

        for(int i : bills){
            if(i == 5){
                fives ++;
            }
            else if(i == 10){
                if(fives >= 1) { 
                    fives --;
                    tens ++;                // 1 5&{
                    }
                else {return false;}
            
        }
       else if(i == 20){         
            
        if( fives >= 1 && tens >= 1){
           fives --;
            tens--;
            }
            else  if(fives >= 3) {
             fives -= 3;
             }

             else{ return false ;}
       }
        }
    return true;

    
}}