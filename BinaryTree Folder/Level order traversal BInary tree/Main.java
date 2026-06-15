/*
class Node {
    int data;
    Node left, right;

    Node(int item) {
        data = item;
        left = right = null;
    }
}
*/
    
    
//Method 1  
class Solution {
    public ArrayList<ArrayList<Integer>> levelOrder(Node root) {
        // code here
        ArrayList<ArrayList<Integer>> arr = new ArrayList<ArrayList<Integer>>();
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int n=q.size();
            ArrayList<Integer> level = new ArrayList<>();
            for(int i=0;i<n;i++){
                Node temp=q.poll();
                level.add(temp.data);
                if(temp.left!=null){
                    q.add(temp.left);
                }
                if(temp.right!=null){
                    q.add(temp.right);
                }
            }
            arr.add(level);
        }
        return arr;
    }
}    
    
    
//Method 2 recursion

class Solution {
    
     public int height(Node root){
        if(root==null){
            return 0;
        }
        return 1+Math.max(height(root.left),height(root.right));
    }
    
    
    public void nodesAtLevel(Node root,ArrayList<Integer> ar,int k,int level){
        if(root==null){
            return;
        }
        if(level==k){
            ar.add(root.data);
        }
        nodesAtLevel(root.left,ar,k,level+1);
        nodesAtLevel(root.right,ar,k,level+1);
    }
    
    public ArrayList<ArrayList<Integer>> levelOrder(Node root) {
        //  code here
        ArrayList<ArrayList<Integer>> arr=new ArrayList<ArrayList<Integer>>();
        int n=height(root);//
        for(int i=1;i<=n;i++){
            ArrayList<Integer> ar=new ArrayList<>();
            nodeAtlevel(root,ar,i,1);
            arr.add(ar);
        }
        return arr;
    }
}