class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n-k+1];
        List<Integer> list = new ArrayList<>();
        Deque<Integer> dq = new ArrayDeque<>();
        int l=0,ind=0;
        for(int r=0;r<n;r++){
            while(!dq.isEmpty() && nums[r]>nums[dq.peekLast()]){
                dq.removeLast();
            }
            dq.addLast(r);
            if(r-l+1==k){
                ans[ind++]=nums[dq.peekFirst()];
                if(l==dq.peekFirst()){
                    dq.removeFirst();
                }
                l++;
            }
        }
        return ans;
    }
}