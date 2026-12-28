import java.util.Scanner;
class Solution3{
    public static void pattern(int n){
        for(int i=1; i<=n; i++){
            for(int j=0; j<=i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
public class pattern3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();
        Solution3.pattern(n);
        sc.close();
    }
}


    

