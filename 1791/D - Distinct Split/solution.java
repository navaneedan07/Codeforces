import java.util.*;
public class DistinctSplit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            String s = sc.next();
            int[] freq = new int[26];
            Arrays.fill(freq,0);
            int[] prefix = new int[n];
            int[] suffix = new int[n];
            int dist = 0;
            for(int i=0; i<n; i++) {
                int ind = s.charAt(i)-'a';
                if(freq[ind]==0)
                    dist++;
                freq[ind]++;
                prefix[i] = dist;
            }
            Arrays.fill(freq,0);
            dist = 0;
            for(int i=n-1; i>=0; i--) {
                int ind = s.charAt(i)-'a';
                if(freq[ind]==0)
                    dist++;
                freq[ind]++;
                suffix[i] = dist;
            }
            int ans = 0;
            for(int i=0; i<n-1; i++) {
                ans = Math.max(prefix[i]+suffix[i+1],ans);
            }
            System.out.println(ans);
        }
    }
    
}