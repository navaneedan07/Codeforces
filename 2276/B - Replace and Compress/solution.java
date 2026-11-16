import java.util.*;
public class ReplaceandCompress {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            String s = sc.next();
            int runs = 1;
            for(int i=1; i<s.length(); i++) {
                if(s.charAt(i-1) != s.charAt(i)) {
                    runs++;
                }
            }
            int ans = 1;
            boolean canIncrease = false;
            boolean canDecrease = false;
            for(int i=1; i<s.length()-1; i++) {
                if(s.charAt(i-1) == s.charAt(i) && s.charAt(i) == s.charAt(i+1))
                    canIncrease = true;
                if(s.charAt(i-1) == s.charAt(i+1) && s.charAt(i) != s.charAt(i+1)) {
                    canDecrease = true;
                }
            }
            if(canIncrease) ans++;
            if(canDecrease) ans++;
            
            System.out.println(ans);
        }
    }
}