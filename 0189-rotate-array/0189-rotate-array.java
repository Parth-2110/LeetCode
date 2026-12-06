class Solution {
    public void rotate(int[] nums, int k) {
        
         int n = nums.length;
        int temp[] = new int[n];       

        if(k > n){
            k = k % n;
        }

        int j = 0;
        for(int i = nums.length - k; i < nums.length; i++){
            temp[j++] = nums[i];
        }

        for(int i = 0; i < n - k; i++){
            temp[j++] = nums[i];
        }    

        j = 0;
        for(int i = 0; i < n ; i++){
            nums[i] = temp[j++];
                      
        }

    }
}