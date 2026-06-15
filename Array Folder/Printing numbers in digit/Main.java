// print numbers in digit
public class Main {
    public static void main(String[] args) {
        int n =4321;
        for(int i=n; i!=0; i=i/10){
            System.out.println(i%10);
        }
        
    }
}