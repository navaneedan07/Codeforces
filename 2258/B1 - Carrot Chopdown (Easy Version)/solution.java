import java.util.*;
public class CarrotChopdown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int[] arr = new int[n];
            int[] freq = new int[m+1];
            Arrays.fill(freq,0);
            for(int i=0; i<n; i++) {
                arr[i] = sc.nextInt();
                freq[arr[i]]++;
            }
            int[] atleast = new int[m+2];
            Arrays.fill(atleast,0);
            for(int i=m; i>=0; i--) {
                atleast[i] = atleast[i+1]+freq[i];
            }
            int ans = 0;
            int count = 0;
            for(int i=1; i<=m; i++) {
                count = atleast[i];
                if(2*i<=m)
                    count += freq[2*i];
                ans = Math.max(count,ans);
            }
            System.out.println(ans);
        }
    }
}