class Solution {
    public int singleNumber(int[] nums) {
        int l = 0;
        for(int i = 0 ; i < nums.length ; i++){
            l = l^nums[i];
        }
        return l;
    }
}
//i/p = {2,2,1};
//o/p = 1 // different number 
