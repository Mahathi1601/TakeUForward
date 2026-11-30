package Hashing;
import java.util.*;
public class CountSubarraysWithGivenXorK {
    // time complexity O(n) and space complexity O(n)
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
        }
        int k = in.nextInt();
        int xor = 0;
        int cnt = 0;
        map.put(0,1);
        for(int i=0;i<n;i++){
            xor^=arr[i];
            if(map.containsKey(xor^k)){
                cnt+=map.get(xor^k);
            }
            map.put(xor,map.getOrDefault(xor,0)+1);
        }
        System.out.println(cnt);
    }
}
