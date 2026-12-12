class Solution {
    public long maxProduct(int[] nums) {
        long first=0;
        long second=0;
        for(int i=0;i<nums.length;i++){
            int x=Math.abs(nums[i]);
            if(first<x){
                second=first;
                first=x;
                }
            else if(x>second)
            second=x;
        }
       return first*second* 100000;
    }
}