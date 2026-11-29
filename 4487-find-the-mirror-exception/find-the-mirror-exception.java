class Solution {
    public int findMirrorException(int[] nums) {
        
        Set<Integer>set=new HashSet<>();
        for(int a:nums)set.add(a);
        for(int i=0;i<nums.length;i++){
            if(!set.contains(helper(nums[i]))){
                return nums[i];
            }
            
        }
        return -1;
        
    }public int helper(int n){
        int s=0;
        while(n>0){
            s=s*10+n%10;
            n/=10;
        }
        return s;
    }
}