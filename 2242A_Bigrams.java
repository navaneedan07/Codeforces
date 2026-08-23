import java.util.*;
public class Bigrams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            boolean bigram = false;
            int count2 = 0;
            for(int i=0; i<n; i++) {
                int x = sc.nextInt();
                if(x>=3) {
                    bigram = true;
                }
                if(x>=2) {
                    count2++;
                }
            }
            if(count2 >= 2) bigram = true;
            System.out.println(bigram ? "YES" : "NO");
        }
    }
}