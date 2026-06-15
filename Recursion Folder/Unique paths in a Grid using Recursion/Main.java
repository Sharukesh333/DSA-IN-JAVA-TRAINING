public class Main {
    public static int totalpath(int i,int j,int m,int n){
       if(i==n || j==m){
                return 0;
    }
    if(i==m-1 && j==n-1){
        return 1;
    }
    return totalpath(i,j+1,n,m) + totalpath(i+1,j,n,m);


}
public static int mop(int m,int n) {
    return totalpath(0,0,m,n);
}
public static void main(String[] args) {
    int n=mop(3,3);
    System.out.println(n);
}
}