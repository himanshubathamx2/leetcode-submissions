class Solution {
    public int countPrimes(int n) {
        int[] arr = new int[n+1];
        Arrays.fill(arr, 1);
        for(int i=2; i < n; i++){
            if(arr[i] == 1){
                for(int j=2*i; j < n; j=j+i){
                    if(arr[j] % arr[i] == 0){
                        arr[j] = 0;
                    } 
                }    
            }
        }
        
        int c = 0;
        for(int i=2; i<n ; i++){
            if(arr[i] == 1)
                c++;
        }
        return c;
    }
}