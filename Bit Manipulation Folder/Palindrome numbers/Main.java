class Solution {
    public static double log2(long value){
        return Math.log(value)/Math.log(2);
    }
    static long isPallindrome(long n) {
        // code here
        int i=0;
        int j=(int)log2(n);
        while(i<j){
            long ithBit =n&(1<<i);
            long jthBit= n&(1<<j);
            if(ithBit!=0){
                ithBit=1;
            }
            if(jthBit!=0){
                jthBit=1;
            }
            if(ithBit !=jthBit){
                return 0;
            }
            i++;
            j--;
        }
        return 1;
    }
}