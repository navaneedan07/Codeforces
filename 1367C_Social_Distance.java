import java.util.*;
public class SocialDistance{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            sc.nextLine();
            String s = sc.nextLine();
            int ans = 0;
            int first = s.indexOf('1');
            if(first == -1) {
                ans += (s.length()+k)/(k+1);
                System.out.println(ans);
                continue;
            }
            ans += first/(k+1);
            int last = first;
            for(int i=first+1; i<s.length(); i++) {
                if(s.charAt(i)=='1') {
                    int gaps = i-last-1;
                    if(gaps >= 2*k+1) {
                        ans += (gaps-k)/(k+1);
                    }
                    last = i;
                }
            }
            ans += (s.length()-last-1)/(k+1);
            System.out.println(ans);
        }
    }
}