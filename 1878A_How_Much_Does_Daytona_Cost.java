import java.util.*;
public class HowMuchDoesDaytonaCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            boolean exists = false;
            for(int i=0; i<n; i++) {
                if(sc.nextInt() == k)
                    exists = true;
            }
            if(exists)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
    }
}