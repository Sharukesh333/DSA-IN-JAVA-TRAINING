class TreeNode{
    int data;
    TreeNode left;
    TreeNode right;
    
    TreeNode(int d){
        data=d;
        left=null;
        right= null;
    }
}
    
public class Main{
    public static boolean SearchNode(TreeNode root,int key){
        if(root==null){
            return false;
        }
        if(root.data==key){
            return true;
        } 
        return SearchNode(root.left,key) || SearchNode(root.right,key);
        
    }
    	public static void main(String[] args) {
		TreeNode root=new TreeNode(1);
		root.left=new TreeNode(2);
		root.right=new TreeNode(3);
		root.left.left=new TreeNode(4);
		root.left.right=new TreeNode(6);
		root.right.left=new TreeNode(5);
		root.right.right=new TreeNode(7);
		root.left.left.left=new TreeNode(10);
		root.right.right.right=new TreeNode(20);
		System.out.println(SearchNode(root,58));
		
    	}
}
