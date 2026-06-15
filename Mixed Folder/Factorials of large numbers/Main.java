class Solution {
    public static void multiply(int n,ArrayList<Integer> number){
        int carry=0;
        for(int i=0;i<number.size();i++){
            int num=n*number.get(i)+carry;
            number.set(i,num%10);
            carry=num/10;
        }
        while(carry!=0){
            number.add(carry%10);
            carry/=10;
        }
        
    }
    public static ArrayList<Integer> factorial(int n) {
        // code here
        ArrayList<Integer> number=new ArrayList<>();
        number.add(1);
        for(int i=2;i<=n;i++){
            multiply(i,number);
        }
        Collections.reverse(number);
        return number;
    }
}