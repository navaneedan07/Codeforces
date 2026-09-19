import java.util.*;
public class DoNotBeDistracted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            String s = sc.next();
            boolean[] seen = new boolean[26];
            boolean sus = false;
            int prev = s.charAt(0)-'A';
            seen[prev] = true;
            for(int i=0; i<n; i++) {
                int curr = s.charAt(i)-'A';
                if(prev != curr) {
                    if(seen[curr]) {
                        sus = true;
                        break;
                    }
                    seen[curr] = true;
                }
                prev = curr;
            }
            if(!sus)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
    }
}