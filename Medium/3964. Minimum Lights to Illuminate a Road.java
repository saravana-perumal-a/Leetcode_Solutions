class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];
        for(int i=0;i<n;i++){
            if(lights[i]>0){
                int l = Math.max(0,i-lights[i]);
                int r = Math.min(n-1,i+lights[i]);
                diff[l]++;
                if(r+1<n){
                    diff[r+1]--;
                }
            }
        }
        int sum=0,ans=0,cnt=0;
        for(int j=0;j<n;j++){
            sum+=diff[j];
            if(sum==0){
                cnt++;
            }
            else{
                ans+=(cnt+2)/3;
                cnt=0;
            }
        }
        ans+=(cnt+2)/3;
        return ans;
    }
}