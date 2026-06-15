/*Complete the function below
Node is as follows:
class Node{
    int data;
    Node left,right;
    Node(int d){
        data=d;
        left=right=null;
    }
}
*/

class GfG {
    int countNodes(Node root){
        if(root== null){
            return 0;
        }
        return 1+countNodes(root.left)+countNodes(root.right);
    }
    boolean checkCompleteBT(Node root,int n,int i){
        if(root==null){
            return true;
        }
        if(i>=n){
            return false;
        }
        return checkCompleteBT(root.left,n,2*i+1) && checkCompleteBT(root.right,n,2*i+2);
    }
        
    boolean isCompleteBT(Node root) {
        int n=countNodes(root);
        return checkCompleteBT(root,n,0);
    }
} 