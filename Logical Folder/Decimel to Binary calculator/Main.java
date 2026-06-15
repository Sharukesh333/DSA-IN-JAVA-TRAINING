// integer to binary converter
public class Main {
    public static void main(String[] args) {
        int[] arr=new int[32];
        int num=15;
        int j=0;
        for(int i=num;i!=0;i=i/2){
            arr[j++]=i%2;
        }
        for(int i=j-1;i>=0;i--){
            System.out.print(arr[i]);
        }
      
    }
}
