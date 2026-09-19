import java.util.*;
public class EatingQueries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int q = sc.nextInt();
            int[] c = new int[n];
            int[] qu = new int[q];
            for(int i=0; i<n; i++) {
                c[i] = sc.nextInt();
            }
            Arrays.sort(c);
            for(int i=0; i<q; i++) {
                qu[i] = sc.nextInt();
            }
            int[] prefix = new int[n];
            prefix[0] = c[n-1];
            for(int i=1; i<n; i++) {
                prefix[i] = prefix[i-1] + c[n-i-1];
            }
            for(int i=0; i<q; i++) {
                int query = qu[i];
                if(query > prefix[n-1]) {
                    System.out.println(-1);
                    continue;
                }
                int low = 0;
                int high = n-1;
                while(low < high) {
                    int mid = low + (high-low)/2;
                    if(prefix[mid] >= query)
                        high = mid;
                    else
                        low = mid+1;
                }
                System.out.println(low+1);
            }
        }
    }
}