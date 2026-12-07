class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        int n=nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,-1);
        int prefixsum=0;
        for(int i=0;i<n;i++){
            prefixsum+=nums[i];
            int a = ((prefixsum % k) + k) % k;
            if(map.containsKey(a)){
                int index=map.get(a);
                if(i-index>=2){
                    return true;
                }
            }
            else {
                map.put(a, i);
            }
        }
        return false;
    }
}