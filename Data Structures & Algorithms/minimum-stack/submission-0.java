class Pair {
    int val1;
    int val2;
    Pair(int val1, int val2) {
        this.val1 = val1;
        this.val2 = val2;
    }
}
class MinStack {
    Stack<Pair> st;
    public MinStack() {
        st = new Stack<>();
    }

    public void push(int val) {
        if (st.isEmpty()) {
            st.push(new Pair(val, val));
        } else {
            st.push(new Pair(val, Math.min(val, st.peek().val2)));
        }
    }

    public void pop() {
        st.pop();
    }

    public int top() {
        return st.peek().val1;
    }

    public int getMin() {
        return st.peek().val2;
    }
}
