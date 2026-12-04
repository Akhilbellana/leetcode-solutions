class Solution {
    public int firstMatchingIndex(String s) {
        int found=-1;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==s.charAt(s.length()-i-1)){
                found=i;
                break;
            }
        }
        return found;
        
    }
}