import java.util.*;
public class MonocarpContest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            int count1=0,count0=0;
            for(int i=0; i<n; i++) {
                arr[i] = sc.nextInt();
                if(arr[i]==1 && (i==0 || i==n-1))
                    count1++;
                if(arr[i]==0 && (i!=0 && i!=n-1))
                    count0++;
            }
            if(arr[0]==0 && arr[n-1]==0)
                System.out.println(0);
            else if(count1>count0)
                System.out.println(-1);
            else
                System.out.println(count1);
        }
    }
}