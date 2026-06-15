
public class Main
{
    public static void printTable(int n,int i,int j){
        if(i>j){
            return;    
        }
        System.out.println(n+ " * " + i+" = "+(n*i));
        printTable(n,i+1,j);
        
    }
	public static void main(String[] args) {
	   printTable(8,3,18);
		
	}
}
