class Solution {
    public int maxArea(int[] heights) {
        int left=0;
        int right=heights.length-1;
        int sum,max=-1;
        while (left < right){
            int length=right-left;
            int height=Math.min(heights[left],heights[right]);
            sum=length*height;
            if (sum > max) max=sum;
            if (heights[left] < heights[right]) left++;
            else right--;

        }
        return max;
    }
}
