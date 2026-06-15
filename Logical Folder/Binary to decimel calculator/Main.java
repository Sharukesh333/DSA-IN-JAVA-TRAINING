// "static void main" must be defined in a public class.
public class Main {
    public static void main(String[] args) {
        int bin=111;
        int res=0;
        int i=0;
        while(bin!=0){
            res=res+(bin%10)*(int)Math.pow(2,i);
            bin=bin/10;
            i++; 
        }
        System.out.print(res);
    }
}