class Solution {
    public int gen(int n){
        int sum = 0;
        while (n > 0) {
        int digit = n % 10;
        sum += digit * digit;
        n /= 10;
        }
        return sum;
    }
    public boolean isHappy(int n) {
        if(n==1){
            return true;
        }
        int slow=n;
        int fast=gen(n);
        while(slow!=fast){
            fast=gen(fast);
            fast=gen(fast);
            slow=gen(slow);
            if(fast==1||slow==1){
                return true; 
            }
        }
        return false;
    }
}