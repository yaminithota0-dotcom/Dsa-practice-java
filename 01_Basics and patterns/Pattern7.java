import java.util.Scanner;
class Solution7{
    public static void pattern(int n){
        for(int i=0; i<n; i++){
            for(int j=0; j<i; j++){
                System.out.print(" ");
            }
            for(int k=0; k< 2*(n-i)-1; k++){
                System.out.print(" * ");
        
            }
            System.out.println();
        }
    }
}
public class Pattern7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();
        Solution7.pattern(n);
        sc.close();
    }
}



    


    



