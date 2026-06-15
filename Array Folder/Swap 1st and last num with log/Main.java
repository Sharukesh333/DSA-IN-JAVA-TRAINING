// swaping the last anf first digit using log 
public class Main
{
    public static void main(String[] args) {
   int a=43536;
   int n=(int)Math.log10(a)+1;
   int f_d=a/(int)Math.pow(10,n-1);
   int l_d=a%10;
   a=a-l_d+f_d;
   a=l_d*(int)Math.pow(10,n-1)+a%(int)Math.pow(10,n-1);
   System.out.print(a);
   }
}
