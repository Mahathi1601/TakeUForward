package Hashing;
import java.util.*;
/// time complexity O(n) and space complexity O(n)
public class longestConsecutiveSequenceInAnArray {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<n;i++){
            arr[i] = in.nextInt();
            set.add(arr[i]);
        }
        int len = 0;
        int max = 0;
        for(int i=0;i<n;i++){
            if(!set.contains(arr[i]-1)){
                len = 1;
                int num = arr[i];
                while(set.contains(num+1)){
                    len++;
                    num++;
                }
                max = Math.max(len,max);
            }
        }
        System.out.println(max);
    }    
}
