class Solution {
    public int findUnique(int[] arr) {
        // code here
        int XOR =0;
        for(int i=0;i<arr.length;i++){
            XOR=XOR^arr[i];
        }
        return XOR;
    }
}