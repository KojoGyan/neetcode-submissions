class Solution {
    public int trap(int[] height) {
        int l=0, r=height.length-1, max_l=height[l], max_r=height[r], rain=0;
        
        while(l<r){
            int lev=0;
            if(height[l]<height[r]){
                l++;
                lev=Math.min(max_l, max_r) - height[l];
            }
            else if(height[l]>height[r]){
                r--;
                lev=Math.min(max_l, max_r) - height[r];
            }
            else {
                l++;
                lev=Math.min(max_l, max_r) - height[l];
            }

            if (height[l]>max_l) max_l=height[l];
            if (height[r]>max_r) max_r=height[r];

            if(lev<1) rain+=0;
            else rain+=lev;
        }

        return rain;
    }
}
