package Hashing;
import java.util.*;
public class longestSubarrayWithSumK {
    // time complexity O(n) and space complexity O(n)
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        HashMap<Long,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        int k = in.nextInt();
        long sum = 0;
        int max = 0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(sum==k){
                max = i+1;
            }
            if(map.containsKey(sum-k)){
                max = Math.max(max,i-map.get(sum-k));
            }
            if(!map.containsKey(sum)){
                map.put(sum,i);
            }
        }
        System.out.println(max);
    }
}
