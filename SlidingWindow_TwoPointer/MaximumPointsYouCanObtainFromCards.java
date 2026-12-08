import java.util.*;
public class MaximumPointsYouCanObtainFromCards {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        int k = in.nextInt();
        int sum = 0;
        for(int i=0;i<k;i++){
            sum+=arr[i];
        }
        int max = sum;
        int right = n-1;
        for(int i=k-1;i>=0;i--){
            sum-=arr[i];
            sum+=arr[right];
            right--;
            max = Math.max(max,sum);
        }
        System.out.println(max);
    }
}
