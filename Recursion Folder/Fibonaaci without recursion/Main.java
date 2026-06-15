
public class Main
{
	public static void main(String[] args) {
		int n=10;
		int a=0;
		int b=1;
		if(n==1){
		    System.out.print("0");
		}
		else if(n==2){
		    System.out.print("0 1");
		}
		else{
		   System.out.print("0 1 ");
		   for(int i=2;i<n;i++){
		       int nxt=a+b;
		       System.out.print(nxt+" ");
		       a=b;
		       b=nxt;
		   }
		}
	}
}
