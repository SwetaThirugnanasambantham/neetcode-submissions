class Solution {
    public int trap(int[] h) {
        int lm=0, rm=0, l=0,r=h.length-1, water=0;
        while(l<r){
            if(h[l]<=h[r]){
                if(h[l]>=lm){
                    lm=h[l];
                }
                else{
                    water+=lm-h[l];
                }
                l++;
            }
            else{
                if(h[r]>=rm){
                    rm=h[r];
                }
                else{
                    water+=rm-h[r];
                }
                r--;
            }
        }
        return water;
    }
}