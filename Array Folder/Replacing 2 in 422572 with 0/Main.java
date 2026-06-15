// Replacing one number with another inside the digits
public class Main
{
    public static void main(String[] args) {
   int mult=1;
   int num=42527;
   int res=0;
   while(num!=0){
       int l_d=num%10;
       if(l_d==2){
           l_d=0;
       }
       res=res+l_d*mult;
       mult=mult*10;
       num=num/10;
    }
        
        System.out.print(res);
    }
}