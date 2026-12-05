class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int maxLen = 0;
        int maxFreq = 0;
        HashMap<Character, Integer> map = new HashMap<>();

        for(int right = 0; right < s.length(); right++){
            //expand 
            char cur = s.charAt(right);
            map.put(cur, map.getOrDefault(cur, 0) +1);
            maxFreq = Math.max(maxFreq, map.get(cur));

            //shrink ( 6 - 4 ( 2 > 1) )
            while((right - left + 1) - maxFreq > k){
                char l = s.charAt(left);
                map.put(l, map.get(l) - 1);
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}

/* 

 X Y Y X.    K = 2

 X Y Y X => X X X X 
 X Y Y X => Y Y Y Y

 A A A B A B B.   K=1

 A A A B A B B => A A A A A B B 
 A A A B A B B => A A A B B B B 

*/
