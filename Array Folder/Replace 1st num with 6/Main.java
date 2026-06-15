//Replacing one number with another number using log 
public class Main{  
    public static void main(String[] args) {
   int a=80000;
   int n=(int)Math.log10(a)+1;
   int res=6*(int)Math.pow(10,n-1)+a%(int)Math.pow(10,n-1);
   System.out.println(res);
    }
}
