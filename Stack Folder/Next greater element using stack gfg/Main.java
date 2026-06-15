class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        // code here
        ArrayList<Integer> res=new ArrayList<>();
        Stack<Integer> st=new Stack<>();
        for(int i=arr.length-1;i>=0;i--){
            while(!st.isEmpty() && arr[i]>=st.peek()){
                st.pop();
            }
            if(st.isEmpty()){
                res.add(-1);
                st.push(arr[i]);
                continue;
            }
            res.add(st.peek());
            st.push(arr[i]);
        }
        Collections.reverse(res);
        return res;
    }
}