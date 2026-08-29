import java.util.*;
public class KefaAndFirstSteps {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n == 0) {
            System.out.println(0);
            return;
        }
        int[] arr = new int[n];
        for(int i=0; i<n; i++)
            arr[i] = sc.nextInt();
        int max = 1, curr = 1;
        for(int i=1; i<n; i++) {
            if(arr[i-1]<=arr[i]) {
                curr += 1;
                max = Math.max(curr,max);
            }
            else {
                curr = 1;
            }
        }
        System.out.println(max);
    }
}