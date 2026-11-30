package BinarySearch;
import java.util.*;
public class SearchXInSortedArray {
    // time complexity O(logn) and space complexity O(1)
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        int x = in.nextInt();
        int l = 0;
        int h = n-1;
        while(l<=h){
            int mid = l+(h-l)/2;
            if(arr[mid]==x){
                System.out.println(mid);
                return;
            }else if(arr[mid]<x){
                l = mid+1;
            }else{
                h = mid-1;
            }
        }
        System.out.println(-1);
    }
}
