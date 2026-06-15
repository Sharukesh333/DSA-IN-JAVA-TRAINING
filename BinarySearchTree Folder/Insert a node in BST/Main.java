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




// class Solution {
//     public Node insert(Node root, int key) {
//         // code here
//         Node temp=root;
//         Node newNode=new Node(key);
//         Node parent=root;
//         while(temp!=null){
//             parent=temp;
//             if(temp.data>key){
//                 temp=temp.left;
//             }
//             else{
//                 temp=temp.right;
//             }
//         }
//         if(parent.data>key){
//             parent.left=newNode;
//         }
//         else{
//             parent.right=newNode;
//         }
//         return root;
//     }
// }


class Solution {
    public Node insert(Node root, int key) {
        // code here
        if(root == null){
            return new Node(key);
        }
        else if(root.data > key){
            root.left = insert(root.left,key);
            
        }else{
            root.right = insert(root.right,key);
        }
        return root;
    }
}