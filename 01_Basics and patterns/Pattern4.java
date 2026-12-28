
import java.util.Scanner;
class Solution4{
    public static void pattern(int n){
        for(int i=1; i<=n; i++){
            for(int j=n; j>=i; j--){
                System.out.print("#");
            }
            System.out.println();
        }
    }
}
public class Pattern4{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();
        Solution4.pattern(n);
        sc.close();
    }
}



    


    

