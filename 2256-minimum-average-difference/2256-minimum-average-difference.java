class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long front[]=new long[n];
        long back[]=new long[n];
        long sum=0;
        for(int i=0;i<n;i++){
            front[i]=(sum+nums[i])/(i+1);
            sum+=nums[i];
        }
        sum=0;
        back[n-1]=0;
        for(int i=n-1;i>0;i--){
            back[i-1]=(sum+nums[i])/(n-i);
            sum+=nums[i];
        }
        long result=Integer.MAX_VALUE;
        int ind=0;
        for(int i=0;i<n;i++){
            if(result>Math.abs(front[i]-back[i])){
                result=Math.abs(front[i]-back[i]);
                ind=i;
            }
        }
        return ind;

    }
}