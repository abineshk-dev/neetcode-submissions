class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        List<Integer>[] bucket=new ArrayList[nums.length+1];
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        } 
        for (int i=0;i<=nums.length;i++){
            bucket[i]=new ArrayList<>();
        }
        for (int key : map.keySet()){
            int freq=map.get(key);
            bucket[freq].add(key);
        }
        List<Integer> top=new ArrayList<>();
        for(int i=bucket.length-1;i>=0 && top.size()<k;i--){
            for (int num:bucket[i]){
                top.add(num);
                if (top.size()==k) break ;
            }
        }
        int[] topArr = new int[top.size()];
        for(int i=0; i<top.size(); i++){
            topArr[i] = top.get(i);
        }
        return topArr;
        
    }
}
