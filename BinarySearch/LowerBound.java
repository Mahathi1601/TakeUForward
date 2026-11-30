package BinarySearch;
import java.util.*;
public class LowerBound {
    //time complexity O(logn) and space complexity O(1)
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        int x = in.nextInt();
        int l = 0;
        int h = n-1;
        int ans = -1;
        while(l<=h){
            int mid =l+(h-l)/2;
            if(arr[mid]>=x){
                ans = mid;
                h = mid-1;
            }else{
                l = mid+1;
            }
        }
        System.out.println(ans);
    }
}
