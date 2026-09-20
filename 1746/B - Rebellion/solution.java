import java.util.*;
public class Rebellion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n =  sc.nextInt();
            int[] arr = new int[n];
            for(int i=0; i<n; i++) {
                arr[i] = sc.nextInt();
            }
            int l =0;
            int r = n-1;
            int operations = 0;
            while(l<r) {
                while(l<r && arr[l]==0)
                    l++;
                while(l<r && arr[r]==1)
                    r--;
                if(l<r) {
                    arr[l] = 0;
                    arr[r] = 1;
                    operations++;
                    l++;
                    r--;
                }
            }
            System.out.println(operations+" ");
        }
    }
}