class Solution {
    public int kthGrammar(int n, int k) {
         if(k==1){
            return 0;
         }

int parent = (k+1)/2;
int row = n-1;

int parentsymbol = kthGrammar(row , parent);

if(k %2 !=0){
    return parentsymbol;
}else{ return 1- parentsymbol;}


    }
}