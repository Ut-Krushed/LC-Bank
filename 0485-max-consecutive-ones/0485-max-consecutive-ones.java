class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max=-1;
        int i=0;
            int count=0;
        while(i<nums.length){
            if(nums[i]==1){
                count++;
            }
            else{
                count=0;
            }
            i++;
            max = Math.max(count , max);
        }
        return max;
    }
}