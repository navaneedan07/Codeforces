import java.util.*;
public class Fence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++) {
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        for(int i=0; i<k; i++) {
            sum += arr[i];
        }
        int min = sum;
        int index = 1;
        for(int l=0,r=k; r<n; l++,r++) {
            sum -= arr[l];
            sum += arr[r];
            if(min>sum) {
                min = sum;
                index = l+2;
            }
        }
        System.out.println(index);
    }
}