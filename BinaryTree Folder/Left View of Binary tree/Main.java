/*
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
}
*/

class Solution {
    int k=1;
    
    public void leftv(Node root,ArrayList<Integer> ar,int level){
        if(root==null){
            return;
        }
        if(level==k){
            ar.add(root.data);
            k++;
        }
        leftv(root.left,ar,level+1);
        leftv(root.right,ar,level+1);
    }
    
    public ArrayList<Integer> leftView(Node root) {
        ArrayList<Integer> ar=new ArrayList<>();
        leftv(root,ar,1);
        return ar;
        
    }
}