class Solution {
    public int[] findBuildings(int[] heights) {
        ArrayList<Integer> res = new ArrayList<>();
        int n = heights.length;

        int max = heights[n - 1];
        res.add(n - 1);

        for(int i = n - 2; i >= 0; i--) {
            if(heights[i] > max) {
                max = heights[i];
                res.add(i);
            }
        }

        Collections.reverse(res);
        int[] result = new int[res.size()];
        for(int i = 0; i < result.length; i++) {
            result[i] = res.get(i);
        }

        return result;
    }
}