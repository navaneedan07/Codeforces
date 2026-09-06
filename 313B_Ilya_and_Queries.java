import java.util.*;
public class IlyaAndQueries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int[] prefix = new int[s.length()];
        prefix[0] = 0;
        for(int i=1; i<s.length(); i++) {
            prefix[i] = prefix[i-1];
            if(s.charAt(i)==s.charAt(i-1))
                prefix[i]++;
        }
        int m = sc.nextInt();
        while(m-- != 0) {
            int l = sc.nextInt();
            int r = sc.nextInt();
            l--;
            r--;
            System.out.println(prefix[r]-prefix[l]);
        }
    }
}
 
//0 1 0 1 1