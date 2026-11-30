package Hashing;
import java.util.*;
public class longestSubarrayWithSum0 {
    // time complexity O(n) and space complexity O(n)
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        HashMap<Long,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        long sum = 0;
        int max = 0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(sum==0){
                max = i+1;
            }
            if(map.containsKey(sum)){
                max = Math.max(max,i-map.get(sum));
            }
            if(!map.containsKey(sum)){
                map.put(sum,i);
            }
        }
        System.out.println(max);
    }
}
