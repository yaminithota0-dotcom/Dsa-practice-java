import java.util.Scanner;
 class Checkarmstrong {
    public static boolean armstrongmethod(int n){
        int N=n;
        int sum=0;
        int digits=String.valueOf(n).length();
        while(n>0){
            int lastdigit=n%10;
            sum+=Math.pow(lastdigit,digits);
            n=n/10; 

        } 
        return N==sum;   
    }
    
}
public class Armstrong{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int n=sc.nextInt();
        boolean result=Checkarmstrong.armstrongmethod(n);
        System.out.println("Is the number an Armstrong number? " + result);
        sc.close();

    }
}
