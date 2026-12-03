import java.util.*;

public class FindMinimumInRotatedSortedArray {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        int minimum = findMin(arr);
        System.out.println(minimum);
    }
    //time complexity - O(logN)
    //space complexity - O(1)
    public static int findMin(int[] arr){
        int l = 0;
        int h = arr.length-1;
        int ans = Integer.MAX_VALUE;
        while(l<=h){
            int mid = l+(h-l)/2;
            if(arr[l]<=arr[h]){
                ans = Math.min(ans,arr[l]);
                break;
            }
            if(arr[l]<=arr[mid]){
                ans = Math.min(ans,arr[l]);
                l = mid+1;
            }else{
                ans = Math.min(ans,arr[h]);
                h = mid-1;
            }
        }
        return ans;
    }
}
