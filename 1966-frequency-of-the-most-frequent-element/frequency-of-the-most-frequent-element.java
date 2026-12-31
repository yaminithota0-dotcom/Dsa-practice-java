class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int l=0;
        long sum=0;
        int maxfrequency=0;
        long operations;
        for(int r=0;r<nums.length;r++){
            long target=nums[r];
            sum+=nums[r];
            operations=target*(r-l+1)-sum;

        while(operations>k){
            sum=sum-nums[l];
            l++;
            operations=target*(r-l+1)-sum;
        }
        maxfrequency=Math.max(maxfrequency,r-l+1);
        }
        return maxfrequency;
        
    }
}