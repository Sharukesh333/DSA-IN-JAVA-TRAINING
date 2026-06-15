import java.util.*;
public class Main {
    static boolean findsum(int arr[]) {
        HashSet<Integer> hs=new HashSet<>();
        int n=arr.length;
        int sum[]=new int[n];
        sum[0]=arr[0];
        for(int i=1; i<n; i++){
            if(arr[i]==0){
                return true;
            }
            else{
                sum[i]=arr[i]+sum[i-1];
            }
        }
        for(int i=0; i<n; i++){
            if(hs.contains(sum[i]) || sum[i]==0){
                return true;
            }
            else{
                hs.add(sum[i]);
            }
        }
        return false;
        
    }
        public static void main(String[] args) {
        int arr[]={1,2,3,-6,4,5,6};
        boolean result=findsum(arr);
        System.out.print(result);
    }
}