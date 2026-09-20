import java.util.*;
public class Marenol {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        while(x-- != 0) {
            int n = sc.nextInt();
            sc.nextLine();
            String a = sc.nextLine();
            String b = sc.nextLine();
            int a1 = 0, b1 = 0;
            int aOdd = 0, bOdd = 0;
            for(int i=0; i<n; i++) {
                if(a.charAt(i)=='1') {
                    a1++;
                    if((i+1)%2 != 0)
                    aOdd++;
                }
                if(b.charAt(i)=='1') {
                    b1++;
                    if((i+1)%2 != 0)
                    bOdd++;
                }
                
            }
            if((aOdd == bOdd) && (a1 == b1))
                System.out.println("YES");
            else
                System.out.println("NO");
        }
    }
}