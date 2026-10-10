import java.util.*;
public class MEXGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] freq = new int[n + 1];
            for (int i=0; i<n; i++) {
                freq[sc.nextInt()]++;
            }
            int x = 0;
            while (freq[x] >= 2*k) {
                x++;
            }
            System.out.println(freq[x] == 2*k - 1 ? "YES" : "NO");
        }
 
    }
}