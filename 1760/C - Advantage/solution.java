import java.util.*;
public class Advantage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            int max1 = Integer.MIN_VALUE;
            int max2 = Integer.MIN_VALUE;
            for(int i=0; i<n; i++) {
                arr[i] = sc.nextInt();
                if(arr[i] > max1) {
                    max2 = max1;
                    max1 = arr[i];
                }
                else if(arr[i] > max2) {
                    max2 = arr[i];
                }
            }
            for(int i=0; i<n; i++) {
                if(arr[i] == max1) {
                    System.out.print((arr[i]-max2)+" ");
                }
                else
                    System.out.print((arr[i]-max1)+" ");
            }
            System.out.println();
        }
    }
}