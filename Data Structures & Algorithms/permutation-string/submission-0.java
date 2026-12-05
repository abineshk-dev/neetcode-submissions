class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int m=s1.length();
        int n=s2.length();
        if(m>n) return false;
        int left=0;
        HashMap<Character,Integer> map1=new HashMap<>();
        HashMap<Character,Integer> map2=new HashMap<>();
        for(char c : s1.toCharArray()){
            map1.put(c,map1.getOrDefault(c,0)+1);
        }
        for(int i=0;i<n;i++){
            char c=s2.charAt(i);
            if(i-left+1>m){
                map2.put(s2.charAt(left),map2.get(s2.charAt(left))-1);
                if(map2.get(s2.charAt(left))==0){
                    map2.remove(s2.charAt(left));
                }
                left++;
            }
            map2.put(c,map2.getOrDefault(c,0)+1);
            if(i-left+1==m){
                if(map1.equals(map2)) return true;
            }
        }
        return false;
    }
}
