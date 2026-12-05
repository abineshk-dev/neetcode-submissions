class Solution {
    String[] letter = {
        " ", " ", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };
    List<String> res = new ArrayList<>();
    String digits;
    public List<String> letterCombinations(String digits) {
        if(digits.length() == 0) return res;
        this.digits = digits;
        backTrack(0, new StringBuilder());
        return res;
    }
    void backTrack(int index, StringBuilder sb){
        if(index == digits.length()){
            res.add(sb.toString());
            return;
        }
        int i = digits.charAt(index) - '0';
        String nextStringValues = letter[i];
        for(char c : nextStringValues.toCharArray()){
            sb.append(c);
            backTrack(index + 1, sb);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
