class Solution {
    public Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {
        Queue<Integer> q1=new LinkedList<>();
        Stack<Integer> st=new Stack<>();
        if(k>q.size()){
            return q;
        }
        for(int i=0;i<k;i++){
            st.push(q.poll());
        }
        while(!q.isEmpty()){
            q1.offer(q.poll());
        }
        while(!st.isEmpty()){
            q.offer(st.pop());
        }
        while(!q1.isEmpty()){
            q.offer(q1.poll());
        }
        return q;
    }
}