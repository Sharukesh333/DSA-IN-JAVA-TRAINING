import java.util.ArrayList;
public class Main {
    static ArrayList<Integer> subarraySum(int[] arr, int target) {
        // code here
        ArrayList<Integer> res=new ArrayList<>();
        int sum=0,i=0, j=0;
        while(i!=arr.length && j<=arr.length){
            if(sum==target){
                res.add(i+1);
                res.add(j);
                break;
            }
            else if(sum<target && j< arr.length){
                sum=sum+arr[j];
                j++;
            }
            else{
                sum=sum-arr[i];
                i++;
            }
        }
        if(res.size()!=2){
            res.add(-1);
            return res;
        }
        return res;
    }
    public static void main(String[] args) {
        ArrayList<Integer> result=new ArrayList<>();
        int arr[]={1,2,3,4,5,6,7};
        result=subarraySum(arr, 20);
        System.out.println(result);
    }
}