class Solution {
    public int maxArea(int[] heights) {
        int max=0;
        int i=0, j=heights.length-1;
        while(i<=j){
            int area=Math.min(heights[i],heights[j])*(j-i);
            if (area>max) max=area;
            if (Math.min(heights[i],heights[j])==heights[i]) i++;
            else if (Math.min(heights[i],heights[j])==heights[j]) j--;
            else i++;
        }
        return max;
    }
}
