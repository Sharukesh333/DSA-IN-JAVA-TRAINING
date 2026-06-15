/*

Definition for singly Link List Node
class Node
{
    int data;
    Node next,prev;

    Node(int x){
        data = x;
        next = null;
        prev = null;
    }
}

You can also use the following for printing the link list.
Node.printList(Node node);
*/

class Solution {
    public static ArrayList<ArrayList<Integer>> findPairsWithGivenSum(int target,
                                                                      Node head) {
                                                                         
        ArrayList<ArrayList<Integer>> res=new ArrayList<ArrayList<Integer>> ();
        Node temp=head,temp2=head;
        while(temp2.next!=null){
            temp2=temp2.next;
        }
        while(temp.data < temp2.data){
            int sum=temp.data+temp2.data;
            if(sum == target){
                ArrayList<Integer> rs=new ArrayList<>();
                rs.add(temp.data);
                rs.add(temp2.data);
                res.add(rs);
            }
            if(sum < target){
                temp=temp.next;
                
            }
            else{
                temp2=temp2.prev;
            }
        }
        
        
        return res;
        
    }
}
