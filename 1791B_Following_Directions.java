import java.util.*;
public class FollowingDirections {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            sc.nextLine();
            String s = sc.nextLine();
            int x = 0, y = 0;
            boolean passed = false;
            for(int i=0; i<n; i++) {
                char c = s.charAt(i);
                if(c=='U')
                    y += 1;
                else if(c=='D')
                    y -= 1;
                else if(c == 'L')
                    x -= 1;
                else
                    x += 1;
                if(x==1 && y==1) {
                    passed = true;
                }
            }
            System.out.println(passed ? "YES" : "NO");
        }
    }
}