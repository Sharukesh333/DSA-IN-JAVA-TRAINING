/*Complete the Given Function

Node is as follows:
class Node{
    int data;
    Node left,right;
    Node(int d){
        data=d;
        left=null;
        right=null;
    }
}*/

class Solution {
    // public int sumTree(Node root){
    //     if(root==null){
    //         return 0;
    //     }
    //     return root.data+sumTree(root.left)+sumTree(root.right);
        
    // }
    // public void toSumTree(Node root) {
    //     // add code here.
    //     if(root==null){
    //         return;
    //     }
    //     root.data=sumTree(root.left)+sumTree(root.right);
    //     toSumTree(root.left);
    //     toSumTree(root.right);
        
        public int sumTree(Node root){
        if(root==null)
            return 0;
            int oldValue=root.data;
            int leftSum=sumTree(root.left);
            int rightSum=sumTree(root.right);
            root.data=leftSum+rightSum;
            return oldValue +leftSum+rightSum;
        }
        public void toSumTree(Node root){
            sumTree(root);
        }
   }
