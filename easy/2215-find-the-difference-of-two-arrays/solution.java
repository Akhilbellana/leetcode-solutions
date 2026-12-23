class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>>list=new ArrayList<>();
        Set<Integer>set1=new HashSet<>();
        for(int n:nums2){
            set1.add(n);
        }
        List<Integer>list1=new ArrayList<>();
        for(int n:nums1){
            if(!set1.contains(n) && !list1.contains(n)){
                list1.add(n);
            }
        }
        list.add(list1);
        ArrayList<Integer>list2=new ArrayList<>();
        Set<Integer>set2=new HashSet<>();
        for(int n:nums1){
            set2.add(n);
        }
        for(int n:nums2){
            if(!set2.contains(n) && !list2.contains(n)){
                list2.add(n);
            }
        }
        list.add(list2);
        return list;
        
    }
}