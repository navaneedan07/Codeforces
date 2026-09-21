import java.util.*;
public class GoodContest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int p1 = sc.nextInt();
            int p2 = sc.nextInt();
            int p3 = sc.nextInt();
            int max = Math.max(Math.max(n-p1,n-p2),n-p3);
            System.out.println(max);
        }
    }
}