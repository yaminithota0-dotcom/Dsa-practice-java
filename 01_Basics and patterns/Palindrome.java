import java.util.Scanner;
class Solution {
    int n;
    public void isPalindrome(int n) {
        int lastdigit;
        this.n=n;
        int reverse=0;
        while(n>0){
            lastdigit=n%10;
            n=n/10;
            reverse=(reverse*10)+lastdigit;
        }
        if(this.n==reverse){
            System.out.print("given number is palindrome");
        }
        else{
            System.out.print("given number is not a palindrome");

        }
    }
            
}
//testing git changes


    
