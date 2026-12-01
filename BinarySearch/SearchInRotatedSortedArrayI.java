import java.util.*;
public class SearchInRotatedSortedArrayI {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        int target = in.nextInt();
        int ans = search(arr,target);
        System.out.println(ans);
    }
    // time complexity = O(logn)
    // space complexity = O(1)
    public static int search(int[] arr, int target){
        int l = 0;
        int h = arr.length-1;
        target = target%arr.length;
        while(l<=h){
            int mid = l+(h-l)/2;
            if(arr[mid]==target){
                return mid;
            }
            if(arr[l]<arr[mid]){
                if(target>=arr[l]&&target<arr[mid]){
                    h = mid-1;
                }else{
                    l = mid+1;
                }
            }else{
                if(target>arr[mid]&&target<=arr[h]){
                    l = mid+1;
                }else{
                    h = mid-1;
                }
            }
        }
        return -1;
    }
}
