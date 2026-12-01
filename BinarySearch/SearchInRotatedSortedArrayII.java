import java.util.Scanner;

public class SearchInRotatedSortedArrayII {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        int target = in.nextInt();
        System.out.println(search(arr,target));
    }
    public static boolean search(int[] arr , int target){
        int l = 0;
        int h = arr.length-1;
        int ans = -1;
        while(l<=h){
            int mid = l+(h-l)/2;
            if(arr[mid]==target){
                return true;
            }
            if(arr[l]==arr[mid] && arr[mid]==arr[h]){
                l++;
                h--;
            }else if(arr[l]<=arr[mid]){
                if(target<arr[mid]&&target>=arr[l]){
                    h = mid-1;
                }else{
                    l = mid+1;
                }
            }else {
                if(target>arr[mid]&&target<=arr[h]){
                    l = mid+1;
                }else{
                    h = mid-1;
                }
            }
        }
        return false;
    }
}
