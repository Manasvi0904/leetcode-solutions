class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int sum=0;
        int max=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]==1){
                sum++;
                max=Math.max(max,sum);
            }else{
                sum=0;
            }
        }
        return max;
    }
}