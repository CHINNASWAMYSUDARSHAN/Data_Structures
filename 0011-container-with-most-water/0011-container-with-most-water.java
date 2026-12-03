class Solution {
    public int maxArea(int[] height) {
        int max=0;
        int low=0,high=height.length-1;
        while(low<high){
            int indexDiff=high-low;
            int min=height[low]<height[high]?height[low]:height[high];
            int water=indexDiff*min;
            if(water>max){
                max=water;
            }
            if(height[low]<height[high]){
                low++;
            }else{
                high--;
            }

        
        }
        return max;
        
    }
}