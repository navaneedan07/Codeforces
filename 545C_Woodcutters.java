import java.util.*;
public class Woodcutters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x = new int[n];
        int[] h = new int[n];
        for(int i=0; i<n; i++) {
            x[i] = sc.nextInt();
            h[i] = sc.nextInt();
        }
        int ans = 1;
        int prev = x[0];
        for(int i=1; i<n; i++) {
            if(x[i]-h[i] > prev) {
                ans++;
                prev = x[i];
            }
            else if(i==n-1 || x[i]+h[i] < x[i+1]) {
                ans++;
                prev = x[i]+h[i];
            }
            else
                prev = x[i];
        }
        System.out.println(ans);
    }
}