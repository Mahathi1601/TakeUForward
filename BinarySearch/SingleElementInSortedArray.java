import java.util.*;

public class SingleElementInSortedArray {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        int number = find(arr);
        System.out.println(number);
    }
    // time complexity - O(logN)
    // Space complexity - O(1)
    public static int find(int[] arr){
        int ans = -1;
        int l = 0;
        int h = arr.length-1;
        while(l<=h){
            int mid = l+(h-l)/2;
            if((mid==0 || arr[mid-1]!=arr[mid]) && (mid==arr.length-1 || arr[mid]!=arr[mid+1])){
                return arr[mid];
            }
            if(mid>0 && arr[mid]==arr[mid-1]){
                if(mid%2==0){
                    h = mid-2;
                }else{
                    l = mid+1;
                }
            }else{
                if(mid%2==0){
                    l=mid+1;
                }else{
                    h=mid-1;
                }
            }
        }
        return ans;
    }
    // can be easily solved using sets but space with O(N)
    public static int findSingle(int[] arr){
        Set<Integer> set = new HashSet<>();
        for(int i : arr){
            if(set.contains(i)){
                set.remove(i);
            }else{
                set.add(i);
            }
        }
        return set.iterator().next();
    }
}
