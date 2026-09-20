import java.util.*;
 
public class NumberMaze {
    public static List<String> generatePermutations(String n) {
        List<String> result = new ArrayList<>();
        permute(n.toCharArray(),0,result);
        Collections.sort(result);
        return result;
    }
    public static void permute(char[] arr, int index, List<String> result) {
        if(index == arr.length) {
            result.add(new String(arr));
            return;
        }
        for(int i=index; i<arr.length; i++) {
            swap(arr,index,i);
            permute(arr,index+1,result);
            swap(arr,index,i);
        }
    }
 
    private static void swap(char[] arr, int index, int i) {
        char temp = arr[index];
        arr[index] = arr[i];
        arr[i] = temp;
    }
 
    public static void compareCodes(String code1, String code2) {
        int A=0, B=0;
        boolean[] matchA = new boolean[code1.length()];
        boolean[] matchB = new boolean[code2.length()];
 
        for(int i=0; i<code1.length(); i++) {
            if(code1.charAt(i)==code2.charAt(i)){
                A++;
                matchA[i]=true;
                matchB[i]=true;
            }
        }
        for(int i=0; i<code1.length(); i++) {
            if(matchA[i]) continue;
            for(int j=0; j<code2.length(); j++) {
                if(!matchB[j] && code1.charAt(i)==code2.charAt(j)) {
                    B++;
                    matchB[j] = true;
                    break;
                }
            }
        }
        System.out.println(A+"A"+B+"B");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t--!=0) {
            String n = sc.next();
            int j = sc.nextInt();
            int k = sc.nextInt();
 
            List<String> perms = generatePermutations(n);
            String code1 = perms.get(j-1);
            String code2 = perms.get(k-1);
            compareCodes(code1,code2);
        }
    }
}