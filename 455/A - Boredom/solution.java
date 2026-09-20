import java.util.*;
public class Boredom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] freq = new int[100001];
        Arrays.fill(freq,0);
        for(int i=0; i<n; i++) {
            arr[i] = sc.nextInt();
            freq[arr[i]]++;
        }
        long[] dp = new long[100001];
        dp[0] = 0;
        dp[1] = freq[1];
        for(int i=2; i<=100000; i++) {
            dp[i] = Math.max(dp[i-1],dp[i-2]+(long)i*freq[i]);
        }
        System.out.println(dp[100000]);
    }
}