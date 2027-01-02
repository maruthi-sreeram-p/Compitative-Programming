class Solution {
    public int secondHighest(String s) {

        TreeSet<Integer> hs = new TreeSet<>();

        for(int i=0 ; i<s.length(); i++){

            if(Character.isDigit(s.charAt(i))){
                 hs.add(s.charAt(i)-'0');
            }
        }
        if(hs.size() <2){
            return -1;
        }
        hs.pollLast();
        return hs.last();
    }
    
}