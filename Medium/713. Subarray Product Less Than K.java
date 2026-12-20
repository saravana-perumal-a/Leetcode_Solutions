class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int n = nums.length;
        int count=0,pro=1,l=0;
        for(int r=0;r<n;r++){
            pro = pro*nums[r];
            while(pro>=k && l<=r){
                pro = pro/nums[l];
                l++;
            }
            count+=(r-l+1);
        }
        return count;
    }
}