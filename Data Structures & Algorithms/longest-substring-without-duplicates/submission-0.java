class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set=new HashSet<>();
        int move=0;
        int max=0;
        for (int i=0;i<s.length();i++){
            char c=s.charAt(i);
            while(set.contains(c)){
                set.remove(s.charAt(move));
                move++;
            }
            set.add(c);
            max=Math.max(max,i-move+1);
        }
        return max;
    }
}
