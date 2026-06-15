class Solution {
        public static Node head2;
        public static boolean checkPalindrome(Node head) {
            if(head==null){
                return true;
            }
            boolean res=checkPalindrome(head.next);
            if(head.data != head2.data){
                return false;
            }
            head2=head2.next;
            return res;
            
        }
        public boolean isPalindrome(Node head) {
            head2=head;
            return checkPalindrome(head);
    }
 }
 