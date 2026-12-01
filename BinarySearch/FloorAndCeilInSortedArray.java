import java.util.*;
public class FloorAndCeilInSortedArray{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        int target = in.nextInt();
        int floor = getFloor(arr,target);
        int ceil = getCeil(arr,target);
        System.out.println(floor+" "+ceil);
    }
    // time complexity = O(logn) 
    // space complexity = O(1)
    public static int getFloor(int[] arr , int target){
        int l = 0;
        int h = arr.length-1;
        int ans = -1;
        while(l<=h){
            int mid = l+(h-l)/2;
            if(arr[mid]<=target){
                ans = arr[mid];
                l = mid+1;
            }else{
                h = mid-1;
            }
        }
        return ans;
    }
    public static int getCeil(int[] arr, int target){
        int l = 0;
        int h = arr.length-1;
        int ans = -1;
        while(l<=h){
            int mid = l+(h-l)/2;
            if(arr[mid]>=target){
                ans = arr[mid];
                h = mid-1;
            }else{
                l = mid+1;
            }
        }
        return ans;
    }
}