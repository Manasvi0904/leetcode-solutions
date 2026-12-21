class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer> res=new HashMap<>();
        for(int i=0;i<n;i++){
            res.put(nums[i],res.getOrDefault(nums[i],0)+1);
            if(res.get(nums[i])>n/2){
                return nums[i];
            }
        }
        return -1;
    }
}