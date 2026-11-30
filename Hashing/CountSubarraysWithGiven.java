package Hashing;
import java.util.*;
public class CountSubarraysWithGiven {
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
        int cnt = 0;
        map.put(0L,1);
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(map.containsKey(sum-k)){
                cnt+=map.get(sum-k);
            }
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        System.out.println(cnt);
    }
}
