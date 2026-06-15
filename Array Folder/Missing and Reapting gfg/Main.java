/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
    ArrayList<Integer> findTwoElement(int arr[]) {
        // code here
        int n=arr.length;
        long nSum=(long)n*(n+1)/2;
        long nSquareSum =(long)n*(n+1)*(2*n+1)/6;
        long arrSum=0, arrSquareSum=0;
        for(int i=0; i<n; i++){
            arrSum+=(long)arr[i];
            arrSquareSum+=(long)arr[i]*arr[i];
        }
        int eq1=(int)(arrSum - nSum); // d-m
        int eq2=(int)(arrSquareSum - nSquareSum); //d^2 - m^2
        eq2=eq2/eq1; //d+m
        int d=(eq1+eq2)/2; // (d-m + d+m)/2
        int m=eq2-d;
        ArrayList<Integer> ar= new ArrayList<>();
        ar.add(d);
        ar.add(m);
        return ar;
    }
	public static void main(String[] args) {
		        
		        
		        
	}
}
