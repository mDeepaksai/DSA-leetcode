class Solution {
    public int minSubarray(int[] nums, int p) {
        int n=nums.length;
        long totalsum=0;
        for(int sum:nums){
            totalsum+=sum;
        }
        int rem = (int)(totalsum % p);
        if(rem==0){
            return 0;
        }
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);
        int curr=0;
        int ans=n;
        for(int i=0;i<n;i++){
            curr=(curr+nums[i])%p;
            int target=(curr-rem+p)%p;
            if(map.containsKey(target)){
                ans=Math.min(ans,i-map.get(target));
            }
            map.put(curr,i);
        }
        return ans==n ? -1:ans;
    }
}