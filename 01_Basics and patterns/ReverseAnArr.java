import java.util.Arrays;
public class ReverseAnArr {
    public static void main(String[] args) {
        int[] arr={2,4,6,8,10};
        int firstindex=0;
        int lastindex=arr.length-1;
        for(int i=0,j=arr.length-1;i<j;i++,j--){
            if(arr[i]!=arr[j]){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }
    }
    System.out.println(Arrays.toString(arr));
}
    
}
