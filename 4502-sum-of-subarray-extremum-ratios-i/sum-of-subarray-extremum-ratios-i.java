class Solution {
    public double extremumRatioSum(int[] nums) {
        double ans=0.0;
        for(int i=0;i<nums.length;i++){
            int min=(int)1e9;
            int max=-(int)1e9;
            for(int j=i;j<nums.length;j++){
                min=Math.min(min,nums[j]);
                max=Math.max(max,nums[j]);
                ans+=(double)max/min;
            }
        }
        return ans;
    }

}