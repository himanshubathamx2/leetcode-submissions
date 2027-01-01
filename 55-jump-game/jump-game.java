class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        int far = 0;
        for(int i=0; i<n; i++){
            if(nums[i] != 0){
                far = Math.max(far, i + nums[i]);
            }else{
                if(far <= i && i < n-1){
                    return false;
                }
            }
        }
        return true;
    }
}