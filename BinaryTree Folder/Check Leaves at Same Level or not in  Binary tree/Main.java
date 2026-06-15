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
    int leafLevel=-1;
    boolean levelOfleaf(Node root,int level){
        if(root==null){
            return true;
        }
        if(root.left==null && root.right==null){
            if(leafLevel==-1){
                leafLevel=level;
            }else if(level!=leafLevel){
                return false;
            }
        }
        return levelOfleaf(root.left,level+1) && levelOfleaf(root.right,level+1);
    }
    boolean check(Node root) {
        // Your code here
        return levelOfleaf(root,1);
        
    }
}
