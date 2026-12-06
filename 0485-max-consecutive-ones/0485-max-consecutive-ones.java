class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {

        int icnt = 0;
        int max = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] != 1){
                icnt = 0;
            }
            else{
                icnt++;
            }

            if(icnt > max){
                max = icnt;
            }
        }
        
        return max;
    }
}