import java.util.*;
public class TurnIntoaPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            char c = sc.next().charAt(0);
            String s = sc.next();
            int ans = 0;
            if(s.length()%2 == 0) {
                int l = s.length()/2-1;
                int r = s.length()/2;
                while(l>=0 && r<s.length()) {
                    if(s.charAt(l)!=s.charAt(r)) {
                        if(s.charAt(l)==c || s.charAt(r)==c)
                            ans += 1;
                        else
                            ans += 2;
                    }
                    l--;
                    r++;
                }
            }
            else {
                int l = s.length()/2-1;
                int r = s.length()/2+1;
                while(l>=0 && r<s.length()) {
                    if(s.charAt(l)!=s.charAt(r)) {
                        if(s.charAt(l)==c || s.charAt(r)==c)
                            ans += 1;
                        else
                            ans += 2;
                    }
                    l--;
                    r++;
                }
            }
            System.out.println(ans);
        }
    }
}
 
// codeforces
 
// fo
// er
// dc
// oe
// cs