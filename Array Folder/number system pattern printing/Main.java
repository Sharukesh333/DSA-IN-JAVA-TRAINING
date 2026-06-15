
public class Main{
	public static void main(String[] args) {
		int n=6;
		int size=2*n-1;
		int a=n-1,b=n-1; //position of centre of square pattern
		for(int i=0;i<size;i++){
		    for(int j=0;j<size;j++){
		        int ctox=Math.max(Math.abs(a-i),Math.abs(b-j)); //
		        System.out.print(ctox+ 1 + " ");
		    }
		    System.out.println();
		}
		
	}
}
