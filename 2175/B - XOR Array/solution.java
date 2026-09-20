import java.util.Scanner;
 
public class xor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int l = sc.nextInt();
            int r = sc.nextInt();
 
            // P[0..n] prefix-xor values (P[0] = 0)
            int[] P = new int[n + 1];
            P[0] = 0;
 
            // choose a base large enough to avoid collisions with small indices
            final int BASE = 1 << 20; // 1048576, well below 1e9
 
            // 1) For 1..l-1 use small distinct values (1..)
            for (int i = 1; i < l; i++) {
                P[i] = i;           // distinct small values
            }
 
            // 2) For l..r-1 use distinct BASE+i values
            for (int i = l; i <= r - 1; i++) {
                P[i] = BASE + i;   // distinct and large, won't collide with small ones
            }
 
            // 3) Force P[r] to equal P[l-1] so f(l,r)=0
            P[r] = P[l - 1];
 
            // 4) For r+1..n continue with BASE + i (distinct)
            for (int i = r + 1; i <= n; i++) {
                P[i] = BASE + i;
            }
 
            // Now produce a[i] = P[i-1] ^ P[i], for i = 1..n
            StringBuilder sb = new StringBuilder();
            for (int i = 1; i <= n; i++) {
                int ai = P[i - 1] ^ P[i];
                // Sanity: ai must be > 0 and <= 1e9
                // With chosen BASE and ranges, this is guaranteed.
                sb.append(ai).append(' ');
            }
            System.out.println(sb.toString().trim());
        }
        sc.close();
    }
}