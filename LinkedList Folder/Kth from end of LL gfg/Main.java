
class Node
{
    int data;
    Node next;
    Node(int d){
    data = d; 
    next = null;   
    }
} 


class Solution {

    // Function to find the data of kth node from
    // the end of a linked list.
    int getKthFromLast(Node head, int k) {
        // Your code here
        Node temp1=head,temp2=head;
        while(k--!=0){
            if(temp2==null){
                return -1;
            }
            temp2=temp2.next;
        }
        while(temp2!= null){
            temp2=temp2.next;
            temp1=temp1.next;
        }
        return temp1.data;
    
    }
}