class Solution {
    public int maxArea(int[] height) {
        int maxwater=0;
        int i=0,r=height.length-1;
        while(i<r){
            int minheight=Math.min(height[i],height[r]);
            int width=r-i;
            maxwater=Math.max(maxwater,minheight*width);
            if(height[i]<height[r]) i++;
            else r--;
        }
        return maxwater;
    }
}