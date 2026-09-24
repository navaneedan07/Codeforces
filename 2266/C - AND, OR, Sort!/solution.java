import java.util.*;
public class ANDORSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            String s = sc.next();
            int r0 = 0;
            for(int i=0; i<n; i++) {
                if(s.charAt(i)=='0')
                    r0++;
            }
            if (s.charAt(0) == '1') {
                System.out.println(r0);
                continue;
            }
            int ans = r0;
            int l1 = 0;
            for(int i=0; i<n; i++) {
                if(s.charAt(i)=='1')
                    l1++;
                else
                    r0--;
                ans = Math.min(ans, r0+l1);
            }
            System.out.println(ans);
        }
    }
}