class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
       boolean[] state = new boolean[110];
       for(int bulb : bulbs){
        state[bulb] = !state[bulb];
       }

       List<Integer> lst = new ArrayList<>();
       int i=0;
       while(i<= 100){
        if(state[i]) lst.add(i);
        i++;
       }
       return lst;
    }
}