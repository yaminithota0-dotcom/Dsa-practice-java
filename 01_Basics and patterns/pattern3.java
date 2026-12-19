import java.util.Scanner;
class Solution{
    public static void pattern(int n){
        for(int i=0; i<=n; i++){
            for(int j=0; j<=n; j++){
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
        Solution.pattern(n);
        sc.close();
    }
}
    

