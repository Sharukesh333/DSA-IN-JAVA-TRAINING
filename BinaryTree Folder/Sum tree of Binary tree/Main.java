
/* A Binary Tree node
class Node
{
    int data;
    Node left, right;

    Node(int item)
    {
        data = item;
        left = right = null;
    }
}
*/


class Solution {
    static int sum(Node root) {
        if (root == null)
            return 0;

        return sum(root.left) + root.data + 
          sum(root.right);
    }
    boolean isSumTree(Node root) {
        // Your code here
        int ls, rs;
        if (root == null || (root.left == null && root.right == null))
            return true;
        ls = sum(root.left);
        rs = sum(root.right);
        return (root.data == ls + rs) && isSumTree(root.left) && isSumTree(root.right);
    }
}



class Solution {
    public int sumTree(Node root){
        if(root==null){
            return 0;
        }
        if(root.left==null && root.right==null){
            return root.data;
        }
        
        int leftSum=sumTree(root.left);
        int rightSum=sumTree(root.right);
        if(leftSum==-1 && rightSum==-1){
            return -1;
        }
        if(root.data!=leftSum+rightSum){
            return -1;
        }
        return root.data+leftSum+rightSum;
    }
    
    boolean isSumTree(Node root) {
        // Your code here
        if(sumTree(root)!=-1){
            return true;
        }
        else{
            return false;
        }
    }
}