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
    public static int countofKey(TreeNode root,int key){
        if(root==null){
            return 0;
        }
        int count=0;
        if(root.data==key){
            count=1;
        }
        return  count + countofKey(root.left,key) + countofKey(root.right,key);
        
    }
    	public static void main(String[] args) {
		TreeNode root=new TreeNode(10);
		root.left=new TreeNode(2);
		root.right=new TreeNode(3);
		root.left.left=new TreeNode(10);
		root.left.right=new TreeNode(6);
		root.right.left=new TreeNode(5);
		root.right.right=new TreeNode(7);
		root.left.left.left=new TreeNode(10);
		root.right.right.right=new TreeNode(20);
		System.out.println(countofKey(root,10));
		
    	}
}
