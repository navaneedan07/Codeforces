import java.util.*;
public class VasyaAndString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        String s = sc.next();
        int ans = 0;
        int cntA = 0, cntB = 0;
        int l=0;
        for(int r=0; r<n; r++) {
            if(s.charAt(r) == 'a')
                cntA++;
            else
                cntB++;
            while(cntA > k && cntB > k) {
                if(s.charAt(l) == 'a')
                    cntA--;
                else
                    cntB--;
                l++;
            }
            ans = Math.max(ans, r-l+1);
        }
        System.out.println(ans);
    }
}