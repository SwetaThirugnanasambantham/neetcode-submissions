class Solution {
    public int maxArea(int[] height) {
        int i=0,j=height.length-1;
        int mi=0,ma=0,k=0;
        while(i<j){
            mi=Math.min(height[i],height[j]);
            k=mi *(j-i);
            ma = Math.max(ma,k);
            if(height[i]<height[j]){
                i++;
            }
            else{
                j--;
            }
        }
        return ma;
    }
}
