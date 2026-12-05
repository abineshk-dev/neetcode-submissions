class Solution {
    public int evalRPN(String[] tokens) {
        Stack<String> stack=new Stack<>();
        int num=0;
        for (int i=0;i<tokens.length;i++){
            if (tokens[i].equals("+")){
                int a=Integer.parseInt(stack.pop());
                int b=Integer.parseInt(stack.pop());
                int n=a+b;
                String s=String.valueOf(n);
                stack.push(s);
            }
            else if (tokens[i].equals("-")){
                int a=Integer.parseInt(stack.pop());
                int b=Integer.parseInt(stack.pop());
                int n=b-a;
                String s=String.valueOf(n);
                stack.push(s);
            }
            else if (tokens[i].equals("*")){
                int a=Integer.parseInt(stack.pop());
                int b=Integer.parseInt(stack.pop());
                int n=a*b;
                String s=String.valueOf(n);
                stack.push(s);
            }
            else if (tokens[i].equals("/")){
                int a=Integer.parseInt(stack.pop());
                int b=Integer.parseInt(stack.pop());
                int n=b/a;
                String s=String.valueOf(n);
                stack.push(s);
            }else
             stack.push(tokens[i]);
        }
        return Integer.parseInt(stack.pop());
        
    }
}
