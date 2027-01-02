class Solution {
    public int secondHighest(String s) {
        
        int largest = -1;
        int sec_large = -1;

        for(int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);

            if(Character.isDigit(ch)){
                int num = ch - '0';
               
               if(num > largest){
                sec_large = largest;
                largest = num;
               }else if(num > sec_large && num != largest){
                sec_large = num;
               }
            }

            
        }
return sec_large;

    }
}