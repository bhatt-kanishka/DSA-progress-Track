class Solution {
    public int kthGrammar(int n, int k) {
        

        if(k==1){
            return 0;
        }


        int parentK = (k+1)/2;


        int parentSymbol = kthGrammar(n - 1, parentK);

        if (k % 2 != 0) {
            return parentSymbol;
        } else {
            return 1 - parentSymbol;
        }
    }
}