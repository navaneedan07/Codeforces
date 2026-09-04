import java.util.*;
public class VanyaAndFence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int h = sc.nextInt();
        int count = 0;
        for(int i=0; i<n; i++) {
            int p = sc.nextInt();
            if(p>h)
                count++;
        }
        System.out.println((n-count+count*2));
    }
}