class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int l=0,r=n-1,water=0;
        int leftmax=height[0],rightmax=height[n-1];
        while(l<r){
            if(leftmax<rightmax){
                if(leftmax<height[l]){
                    leftmax=height[l];
                }
                else{
                    water+=leftmax-height[l];
                    l++;
                }
            }
            else{
                if(rightmax<height[r]){
                    rightmax=height[r];
                }
                else{
                    water+=rightmax-height[r];
                    r--;
                }
            }
        }
        return water;
    }
}