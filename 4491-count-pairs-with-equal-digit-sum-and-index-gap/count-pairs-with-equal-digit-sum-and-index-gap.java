class Solution {
    public long countPairs(int[] nums, int d) {
        if(nums.length==1)return 0;
        int[]arr=new int[nums.length];
        int id=0;
        for(int a:nums){
            if(a<10)arr[id++]=a;
            else{
                int sum=0;
                while(a>0){
                    sum+=a%10;
                    a/=10;
                }
                arr[id++]=sum;
            }
        }
        Map<Integer,Integer>map=new HashMap<>();
        long count=0;
        for(int i=d;i<arr.length;i++){
            map.put(arr[i-d],map.getOrDefault(arr[i-d],0)+1);
            count+=map.getOrDefault(arr[i],0);
        }
        return count;
    }
}