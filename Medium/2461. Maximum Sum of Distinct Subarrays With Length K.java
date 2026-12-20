class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        long maxsum=0,sum=0;
        Set<Integer> set = new HashSet<>();
        int left=0,n=nums.length;
        for(int r=0;r<n;r++){
            while(set.contains(nums[r])){
                sum-=nums[left];
                set.remove(nums[left]);
                left++;
            }
            set.add(nums[r]);
            sum+=nums[r];
            if(r-left+1==k){
                maxsum=Math.max(maxsum,sum);
                sum-=nums[left];
                set.remove(nums[left]);
                left++;
            }
        }
        return maxsum;
    }
}