/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

/*

intervals of object [start, end];
 minimun num of room is required;

 



*/

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        TreeMap<Integer, Integer> map = new TreeMap<>();

        for(Interval i : intervals) {
            int start = i.start;
            int end = i.end;

            map.put(start, map.getOrDefault(start, 0) + 1);
            map.put(end, map.getOrDefault(end, 0) - 1);
             
        }

            int prev = 0;
            int res = 0;

            for(int key : map.keySet()) {
                prev += map.get(key);
                res = Math.max(res, prev);
            }

        return res;
    }
}

/**

0,40 5,10 15,20


+1, -1.... 5(+1) 10(-1)... 15(+1) (-1)

1 ...1....-1..1......-1........ -1


*/


