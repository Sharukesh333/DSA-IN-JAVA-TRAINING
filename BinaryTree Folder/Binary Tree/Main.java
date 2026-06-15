/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/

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
    
    public static int countNode(TreeNode root){
        if(root==null){
            return 0;
        }
        return 1+countNode(root.left)+countNode(root.right);
        
    }
    
    public static int countLeaf(TreeNode root){
        if(root==null){
            return 0;
        }
        if(root.left==null && root.right==null){
            return 1;
        }
        return countLeaf(root.left)+countLeaf(root.right);
    }
    
    public static int countNonLeaf(TreeNode root){
        if(root==null){
            return 0;
        }
        if(root.left==null && root.right==null){
            return 0;
        }
        return 1+countNonLeaf(root.left)+countNonLeaf(root.right);
    }
    
    public static int countTwoChildNodes(TreeNode root){
        if(root==null){
            return 0;
        }
        if(root.left!=null && root.right!=null){
            return 1+countTwoChildNodes(root.left)+countTwoChildNodes(root.right);
        }
        
        return countTwoChildNodes(root.left)+countTwoChildNodes(root.right);
    }
    
    public static int countTOneChildNodes(TreeNode root){
        if(root==null){
            return 0;
        }
        if(root.left==null && root.right!=null || root.left!=null && root.right==null){
            return 1;
        }
        
        return countTOneChildNodes(root.left)+countTOneChildNodes(root.right);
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
		System.out.println("Total Nodes: "+ countNode(root));
		System.out.println("Leaf Nodes: "+ countLeaf(root));
		System.out.println("NonLeaf Nodes: "+ countNonLeaf(root));
		System.out.println("TwoChild Nodes: "+ countTwoChildNodes(root));
		System.out.println("OneChild Nodes: "+ countTOneChildNodes(root));
	}
}
