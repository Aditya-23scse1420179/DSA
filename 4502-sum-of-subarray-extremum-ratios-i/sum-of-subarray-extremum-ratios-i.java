class Solution {
    public double extremumRatioSum(int[] nums) {
        double ans=0.0;
        for(int i=0;i<nums.length;i++){
            for(int j=i;j<nums.length;j++){
                int min=(int)1e9;
                int max=-(int)1e9;
                for(int k=i;k<=j;k++){
                    min=Math.min(min,nums[k]);
                    max=Math.max(max,nums[k]);
                }
                ans+=(double)max/min;
            }
        }
        return ans;
    }

}