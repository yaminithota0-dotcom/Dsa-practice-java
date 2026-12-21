import java.util.Scanner;
class OddNumbers{
    public static int Findodd(int[] arr){
    int count=0;
       for(int i=0;i<arr.length;i++){
          if(arr[i]%2==0){
            
          }
          else{
            
          count++;
       } 
    }
    return count;
}
}
public class CountOfOdd{
    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       System.out.print("enter number of elements in array:" );
       int n=sc.nextInt();
       int arr[]=new int[n];
       System.out.print("enter elements in array");
       for(int i=0;i<n;i++){
          arr[i]=sc.nextInt();
       }
        int oddCount= OddNumbers.Findodd( arr);
        System.out.println(oddCount);
        sc.close();
 
    }
}
