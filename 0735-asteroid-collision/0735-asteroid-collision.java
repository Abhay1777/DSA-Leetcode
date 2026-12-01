class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < asteroids.length; i++) {

            int curr = asteroids[i];
            boolean alive = true;

            while (!st.isEmpty() && st.peek() > 0
                   && curr < 0) {

                if (st.peek() < Math.abs(curr)) 
                {
                    st.pop();
                }
                else if (st.peek() > Math.abs(curr)) 
                {
                    alive = false;
                    break;
                }
                else {
                    st.pop();
                    alive = false;
                    break;
                }
            }

            if (alive) {
                st.push(curr);
            }
        }

        int[] ans = new int[st.size()];

        for (int i = ans.length - 1; i >= 0; i--) {
            ans[i] = st.pop();
        }

        return ans;
    }
}