class Solution {
    public int removeDuplicates(int[] nums) {
      TreeSet<Integer> tset = new TreeSet<>();

       for(int i : nums){
        tset.add(i);
       }

       int i = 0;
       for(int j: tset){
        nums[i++] = j;
       }

       return i;
    }
}