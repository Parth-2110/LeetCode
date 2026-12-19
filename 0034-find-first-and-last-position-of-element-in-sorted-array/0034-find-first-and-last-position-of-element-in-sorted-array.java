class Solution {
    public int[] searchRange(int[] nums, int target) {

        int first = firstOcc(nums,target);
        int last = lastOcc(nums,target);

        return new int[]{first,last};
        
    }

    public int firstOcc(int[] nums, int target){

        int left = 0;
        int right = nums.length - 1;

        int ans = -1;

        while(left <= right){

            int mid = (left + right)/2;

           if(nums[mid] == target){
            ans = mid;
            right = mid - 1;
           }

           else if(nums[mid] > target){
            right = mid - 1;
           }

           else{
            left = mid + 1;
           }
        }

        return ans;
    }


    public int lastOcc(int[] nums, int target){

        int left = 0;
        int right = nums.length - 1;

        int ans = -1;
        while(left <= right){

            int mid = (left + right)/2;

            if(nums[mid] < target){
                left = mid + 1;
            }

            else if(nums[mid] > target){
                right = mid - 1;
            }

            else{
                ans = mid;
                left = mid + 1;
            }
        }

        return ans;
    }
}