import java.util.*;
public class BlackAandWhiteStripe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            String s = sc.next();
            int ans = Integer.MAX_VALUE;
            int l = 0;
            int change = 0;
            int eq = 0;
            for(int r=0; r<n; r++) {
                if(s.charAt(r)=='W') {
                    change++;
                }
                eq++;
                if(eq==k) {
                    ans = Math.min(ans,change);
                    if(s.charAt(l)=='W') {
                        change--;
                    }
                    l++;
                    eq--;
                }
            }
            System.out.println(ans);
        }
    }
}