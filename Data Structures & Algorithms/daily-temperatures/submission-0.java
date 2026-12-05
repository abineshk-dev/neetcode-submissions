class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] res = new int[n];
        Stack<Integer> stack = new Stack<>(); // store indices

        for (int i = n - 1; i >= 0; i--) {
            // pop all days with temp <= current temp
            while (!stack.isEmpty() && temperatures[stack.peek()] <= temperatures[i]) {
                stack.pop();
            }

            // if stack empty → no warmer day
            if (stack.isEmpty()) {
                res[i] = 0;
            } else {
                res[i] = stack.peek() - i; // index difference
            }

            stack.push(i); // push current day index
        }

        return res;
        
        }
        
}
