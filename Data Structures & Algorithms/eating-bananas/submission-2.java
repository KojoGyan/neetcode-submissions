class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l=0, r=0,ans=r;
        for(int i: piles){
            if (i>r) r=i;
        }
        while(l<=r){
            int kh=0;
            int k=(l+r)/2;
            for(int i: piles){
                kh+=Math.ceil((double)i/k);
            }
            if(kh>h) l=k+1;
            else {
                r=k-1;
                ans=k;
                }
        }
        
        return ans;
    }
}
