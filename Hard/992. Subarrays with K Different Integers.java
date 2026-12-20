class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return Atmost(nums,k)-Atmost(nums,k-1);
    }
    public int Atmost(int[] nums,int k){
        int n = nums.length;
        int l=0,count=0;
        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int r=0;r<n;r++){
            mp.put(nums[r],mp.getOrDefault(nums[r],0)+1);
            while(mp.size()>k){
                mp.put(nums[l],mp.get(nums[l])-1);
                if(mp.get(nums[l])==0){
                    mp.remove(nums[l]);
                }
                l++;
            }
            count+=r-l+1;
        }
        return count;
    }
}