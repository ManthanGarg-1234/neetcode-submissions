class MinStack {
    Stack<Long> st;
    long min;

    public MinStack() {
        st = new Stack<>();
    }

    public void push(int value) {
        if (st.isEmpty()) {
            min = value;
            st.push((long) value);
        } else if (value < min) {
            st.push(2L * value - min);
            min = value;
        } else
            st.push((long) value);
    }

    public void pop() {
        if (st.isEmpty())
            return;
        long x = st.pop();
        if (x < min) {
            min = 2 * min - x;
        }
    }

    public int top() {
        long x = st.peek();
        if (x < min) {
            return (int) min;
        }
        return (int) x;
    }

    public int getMin() {
        return (int) min;
    }
}