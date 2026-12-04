class Solution {
    public int clumsy(int n) {
        Deque<Integer> st = new ArrayDeque<>();
        st.push(n);
        int op = 0;
        for (int i = n - 1; i >= 1; i--) {
            switch (op % 4) {
                case 0: st.push(st.pop() * i); break;
                case 1: st.push(st.pop() / i); break;
                case 2: st.push(i); break;
                case 3: st.push(-i); break;
            }
            op++;
        }
        int sum = 0;
        for (int v : st) sum += v;
        return sum;
    }
}