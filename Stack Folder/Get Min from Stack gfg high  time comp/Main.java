class SpecialStack {
        Stack <Integer> st=new Stack<>();
        Stack <Integer> m_st=new Stack<>();
    public SpecialStack() {
        
    }

    public void push(int x) {
        if(st.isEmpty()){
            st.push(x);
            m_st.push(x);
        }else if(x<=m_st.peek()){
            st.push(x);
            m_st.push(x);
        }else{
            st.push(x);
        }
    }

    public void pop() {
        // Remove the top element from the Stack
        if(st.peek()==m_st.peek()){
            st.pop();
            m_st.pop();
        }
        else{
            st.pop();
        }
    }

    public int peek() {
        // Returns top element of the Stack
        if(!st.isEmpty()){
            return st.peek();
        }
            return -1;
    }

    boolean isEmpty() {
        // Check if the stack is empty
        return st.isEmpty();
    }

    public int getMin() {
        // Finds minimum element of Stack
        if(!m_st.isEmpty()){
            return m_st.peek();
        }
    return -1;
    }
}