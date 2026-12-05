class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Stack<Double> stack=new Stack<>();
        TreeMap<Integer,Integer> map=new TreeMap<>(Collections.reverseOrder());
        for (int i=0;i<position.length;i++){
            map.put(position[i],i);
        }
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            int denom=entry.getValue();
            double time=(double)(target-position[denom])/speed[denom];

            if((stack.empty()) || time > stack.peek() )
             stack.push(time);
            
        } 
        return stack.size();
    }
}
