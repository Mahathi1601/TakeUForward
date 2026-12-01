import java.util.*;
public class SearchInsertPosition{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        int target = in.nextInt();
        int ans = searchInsert(arr,target);
        System.out.println(ans);
    }
    // time complexity = O(logn) 
    // space complexity = O(1)
    public static int searchInsert(int[] arr , int target){
        int l = 0;
        int h = arr.length-1;
        int ans = 0;
        while(l<=h){
            int mid = l+(h-l)/2;
            if(arr[mid]==target){
                return mid;
            }else if(arr[mid]<=target){
                l = mid+1;
                ans = l;
            }else{
                h = mid-1;
            }
        }
        return ans;
    }
}