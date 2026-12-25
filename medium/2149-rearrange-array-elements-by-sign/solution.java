class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[]res=new int[nums.length];
        int i=0;
        int j=0;
        int idx=0;
        while(idx<nums.length){
            if(idx%2==0){
                if(i<nums.length && nums[i]>0){
                    res[idx]=nums[i];
                    idx++;
                }
                i++;
            }else{
                if(j<nums.length && nums[j]<0){
                    res[idx]=nums[j];
                    idx++;
                }
                j++;
            }
        }
        return res;

    }
}