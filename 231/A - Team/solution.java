import java.util.*;
public class Team {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();
         int count = 0;
         while(n-- != 0) {
             int people = 3;
             int ans = 0;
             while(people != 0) {
                int a = sc.nextInt();
                if(a==1)
                    ans++;
                people--;
             }
             if(ans >= 2)
                count++;
         }
         System.out.print(count);
     }
}