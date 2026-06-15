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
        // code here
    int k=1;
    
    public void rightv(Node root,ArrayList<Integer> ar,int level){
        if(root==null){
            return;
        }
        if(level==k){
            ar.add(root.data);
            k++;
        }
        rightv(root.right,ar,level+1);
        rightv(root.left,ar,level+1);
    }
    
    public ArrayList<Integer> rightView(Node root) {
        ArrayList<Integer> ar=new ArrayList<>();
        rightv(root,ar,1);
        return ar;
        
    }
}
