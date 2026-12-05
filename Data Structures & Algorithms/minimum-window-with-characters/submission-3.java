class Solution {
    public String minWindow(String s, String t) {
        
        if(t.isEmpty()) return "";
        int formed=0;
        int left=0;
        int res[]={-1,-1};
        int resLen=Integer.MAX_VALUE;

        HashMap<Character,Integer> map1=new HashMap<>();
        HashMap<Character,Integer> map2=new HashMap<>();
        
        for(int i=0;i<t.length();i++){
            map1.put(t.charAt(i),map1.getOrDefault(t.charAt(i),0)+1);
        }
        int required=map1.size();
        
        for(int i=0;i<s.length();i++){
            map2.put(s.charAt(i),map2.getOrDefault(s.charAt(i),0)+1);
            if(map1.containsKey(s.charAt(i)) && map2.get(s.charAt(i))
            .equals(map1.get(s.charAt(i)))){
                formed++;
            }

            while (formed==required){
                if((i-left+1) < resLen){
                    resLen=i-left+1;
                    res[0]=left;
                    res[1]=i;
                }
            char lPointer=s.charAt(left);
            map2.put(lPointer,map2.get(lPointer)-1);
            if(map1.containsKey(lPointer) &&
             map2.get(lPointer) < map1.get(lPointer)){
                formed--;
             }
             left++;
            }
        }
       return resLen==Integer.MAX_VALUE ? "" : s.substring(res[0],res[1]+1);
    }
}
