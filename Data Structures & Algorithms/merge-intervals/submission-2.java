class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        if(n == 1) return intervals;
        List<int[]> res = new ArrayList<>();
        int[] start = new int[n];
        int[] end  = new int[n];
        for(int i = 0; i < n; i++){
            start[i] = intervals[i][0];
            end[i] = intervals[i][1];
        }
        Arrays.sort(start);
        Arrays.sort(end);
        int lastEnd = end[0];
        int lastStart = start[0];
        for(int i = 1; i < n; i++){
            if(start[i] <= lastEnd){
                lastEnd = Math.max(end[i], lastEnd);
            }
            else {
                res.add(new int[]{lastStart, lastEnd});
                lastEnd = end[i];
                lastStart = start[i];
            }
        }
        res.add(new int[]{lastStart, lastEnd});
        return res.toArray(new int[res.size()][]);
    }
}
