import java.util.*;
public class AntonAndDanik {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        int d=0, a=0;
        for(int i=0; i<n; i++) {
            if(s.charAt(i)=='D')
                d++;
            else
                a++;
        }
        if(a==d)
            System.out.println("Friendship");
        else if(a>d)
            System.out.println("Anton");
        else
            System.out.println("Danik");
    }
}