/*class Node
{
    int data;
    Node left, right;

    Node(int item)
    {
        data = item;
        left = right = null;
    }
}*/

class Solution {
    
        public static int height(Node root){
            if(root==null){
                return 0;
            }
            return 1+Math.max(height(root.left),height(root.right));
        }
        
        public static void nodeAtlevel(Node root,ArrayList<Integer> ar,int k,int level){
            if(root == null){
                return;
            }
            if(level==k){
                ar.add(root.data);
            }
            nodeAtlevel(root.left,ar,k,level+1);
            nodeAtlevel(root.right,ar,k,level+1);
            }
        public ArrayList<ArrayList<Integer>> levelOrder(Node root) {
        //  code here
        ArrayList<ArrayList<Integer>> arr=new ArrayList<ArrayList<Integer>>();
        int n=height(root);
        for(int i=1;i<=n;i++){
            ArrayList<Integer> ar=new ArrayList<>();
            nodeAtlevel(root,ar,i,1);
            arr.add(ar);
            
        }
        return arr;
    }
}