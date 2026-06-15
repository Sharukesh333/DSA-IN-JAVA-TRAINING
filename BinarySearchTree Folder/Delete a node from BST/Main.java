/*
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    public Node rightMost(Node root){
        Node temp=root;
        while(temp.right!=null){
            temp=temp.right;
        }
        return temp;
    }
    public Node delNode(Node root, int x) {
        // code here
        if(root==null){
            return root;
        }
        else if(root.data>x){
            root.left=delNode(root.left,x);
        }
        else if(root.data<x){
            root.right=delNode(root.right,x);
        }
        else{
            if(root.left==null && root.right==null){
                return null;
            }
            if(root.left==null){
                return root.right;
            }
            if(root.right==null){
                return root.left;
            }
            Node replacement=rightMost(root.left);
            root.data=replacement.data;
            root.left=delNode(root.left,replacement.data);
        }
        return root;
   
        
    }
}

