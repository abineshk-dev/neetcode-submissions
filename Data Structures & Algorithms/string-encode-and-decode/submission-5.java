class Solution {

    public String encode(List<String> strs) {
        String str="";
        for (int i=0;i<strs.size();i++){
            str +=strs.get(i)+"~";
        }
        return str;

    }

    public List<String> decode(String str) {
        int i=0;
        int move=0;
        String s="";
        List<String> res=new ArrayList<>();
        while(i < str.length()){
            if(str.charAt(move)!='~'){
                move++;
            }
            if(str.charAt(move)=='~'){
                s=str.substring(i,move);
                move++;
                i=move;
                res.add(s);
                s="";
            }
        }
        return res;
    }
}
