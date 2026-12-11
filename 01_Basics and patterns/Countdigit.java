import java.util.Scanner;
class FindSolution {
    public int countDigit(int n) {
        if(n==0){
            return 1;
        }
            int count=0;
            while(n>0){
                n=n/10;
                count++;
                
            }
            
        return count;

    }
}
public class Countdigit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number to count the digits: ");
        int n=sc.nextInt();
        FindSolution s=new FindSolution();
        int result=s.countDigit(n);
        System.out.print("The number of digits in the given number is: "+result);
    }
}
