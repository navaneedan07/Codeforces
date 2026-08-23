import java.util.*;
public class ICPCBalloons {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            sc.nextLine();
            String s = sc.nextLine();
            HashSet<Character> set = new HashSet<>();
            int count = 0;
            for(int i=0; i<s.length(); i++) {
                if(set.contains(s.charAt(i))) {
                    count += 1;
                }
                else {
                    set.add(s.charAt(i));
                    count += 2;
                }
            }
            System.out.println(count);
        }
    }
}