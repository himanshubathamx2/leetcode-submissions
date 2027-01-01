class Solution {
    public int countPrimes(int n) {
        int[] nums = new int[n];
        Arrays.fill(nums, 1);
        for(int i=2; i<n; i++){
            if(nums[i] != 1)
                continue;
            for(int j=2*i; j<n; j=j+i){
                if(j % i == 0){
                    nums[j] = 0;
                }
            }
        }   
        
        int c = 0;
        for(int i=2; i<n; i++){
            if(nums[i] == 1)
                c++; 
        }
        return c;
    }
}