// tax calculation of salary using indian income tax slabs table
import java.util.*;
class Main {
    public static void main(String[] args) {
        int n=1250000;
        double tax;
        if(n<=1200000){
             System.out.println("no tax");
        }
        else if(n>1200000 && n<=1600000){
            tax=60000.0+(n-1200000)*0.15;
             System.out.println(tax);
        }
         else if(n>1600000 && n<=2000000){
            tax=60000.0+60000.0+(n-1600000)*0.2;
             System.out.println(tax);
    }
          else if(n>2000000 && n<=2400000){
            tax=60000.0+60000.0+80000.0+(n-2000000)*0.25;
             System.out.println(tax);
}
        else{
            tax=60000.0+60000.0+80000.0+100000.0+(n-2400000)*0.3;
             System.out.println(tax);
        }
}
}