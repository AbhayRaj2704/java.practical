class Solution {
    public boolean containsDuplicate(int[] nums) {
       HashSet<Integer> sam=new HashSet<>();
       for(int num:nums){
        if(!sam.add(num)) return true;
       }
        return false;
    }
}