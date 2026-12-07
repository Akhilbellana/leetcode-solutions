class Solution {
    public long sumAndMultiply(int n) {
        String s=String.valueOf(n);
        int sum = 0;
        long x = 0;
        for(int i=0;i<s.length();i++){
            sum+=s.charAt(i)-'0';
            if((s.charAt(i)-'0')!=0){
                x=x*10+s.charAt(i)-'0';
            }
        }
        return x * sum;

    }

}