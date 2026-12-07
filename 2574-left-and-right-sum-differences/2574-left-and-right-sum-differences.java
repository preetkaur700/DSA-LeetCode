class Solution {
    public int[] leftRightDifference(int[] nums) {
        int[] rightsum = new int[nums.length];
        int[] leftsum = new int[nums.length];
        int[] result = new int[nums.length];

         
        int totalsum=0;

        for(int i=0;i<nums.length;i++){
            totalsum+=nums[i];
        }

        int currleft=0;
        for(int i=0;i<nums.length;i++){
            leftsum[i]=currleft;
            rightsum[i] = totalsum-nums[i]-currleft;
            result[i] = Math.abs(leftsum[i]-rightsum[i]);
            currleft += nums[i];
        }
        return result;


        
    }
}