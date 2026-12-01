class Solution {
    public int removeElement(int[] nums, int val) {
        int n=nums.length;
        int i=0;
        int j=0;
        for(int k=0;k<n;k++){
            if(nums[k]!=val){
                nums[i]=nums[k];
                i++;
                j++;
            }
        }
        return j;
    }
}