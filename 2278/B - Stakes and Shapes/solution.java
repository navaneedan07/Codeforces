import java.util.*;
 
public class StakesandShapes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- != 0) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            int z = sc.nextInt();
 
            int n = x + y + z;
 
            if (x >= y) {
                System.out.println("P".repeat(n));
            }
            else if (y >= z) {
                System.out.println("R".repeat(n));
            }
            else {
                System.out.println("S".repeat(n));
            }
        }
    }
}