class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        int pos = 0;
        int neg = 1;

        for(int no : nums){
            if(no > 0){
                ans[pos] = no;
                pos += 2;
            }

            if(no < 0){
                ans[neg] = no;
                neg += 2;
            }
        }

        return ans;
        
    }
}