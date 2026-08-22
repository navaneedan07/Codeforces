import java.util.*;
public class BossFight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- != 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            int[] freq = new int[1001];
            Arrays.fill(freq,0);
            int maxFreq = 0;
            int maxValue = -1;
            int sum = 0;
            for(int i=0; i<n; i++) {
                arr[i] = sc.nextInt();
                sum += arr[i];
                freq[arr[i]]++;
                if(maxFreq <= freq[arr[i]]) {
                    maxValue =  arr[i];
                    maxFreq = freq[arr[i]];
                }
            }
            int remFreq = n-maxFreq;
            if(maxFreq <= remFreq+1)
                System.out.println(sum);
            else {
                System.out.println((sum - maxFreq*maxValue + (remFreq+2)*maxValue));
            }
        }
    }
}