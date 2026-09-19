import java.util.*;
public class MostSimilarWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            String[] s = new String[n];
            for(int i=0; i<n; i++) {
                s[i] = sc.next();
            }
            int ans = Integer.MAX_VALUE;
            for(int i=0; i<n; i++) {
                for(int j=i+1; j<n; j++) {
                    String s1 = s[i];
                    String s2 = s[j];
                    int cnt = 0;
                    for(int k=0; k<m; k++) {
                        cnt += Math.abs(s1.charAt(k)-s2.charAt(k));
                    }
                    ans = Math.min(ans,cnt);
                }
            }
            System.out.println(ans);
        }
    }
}