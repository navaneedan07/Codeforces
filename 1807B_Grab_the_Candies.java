import java.util.*;
public class GrabTheCandies {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            int oddTotal = 0, evenTotal = 0;
            for(int i=0; i<n; i++) {
                arr[i] = sc.nextInt();
                if(arr[i]%2!=0) {
                    oddTotal += arr[i];
                }
                else {
                    evenTotal += arr[i];
                }
            }
            if(evenTotal>oddTotal)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
    }
}