class Solution {
    public void rotate(int[] nums, int k) {   

        int n = nums.length;  

        if(k > n){
            k = k % n;
        }

        reverseArray(0,n-1,nums);
        reverseArray(k,n-1,nums);
        reverseArray(0,k - 1,nums);

        

    }
    public void reverseArray(int left, int right, int[] nums){

            while(left < right){
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left++;
                right--;
            }
        }
}