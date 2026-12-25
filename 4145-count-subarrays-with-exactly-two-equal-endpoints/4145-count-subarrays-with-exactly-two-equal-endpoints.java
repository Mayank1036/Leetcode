class Solution {
    public int countSubarrays(int[] nums) {
        int count = 0;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0 ;i<nums.length ; i++){
            if(set.contains(nums[i])) count++;
            else set.add(nums[i]);
        }
        return count;
    }
}