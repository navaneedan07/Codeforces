import java.util.Scanner;
 
public class AsciiArtContest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int gemini = sc.nextInt();
        int chatGPT = sc.nextInt();
        int claude = sc.nextInt();
 
        int diff1 = Math.abs(gemini-chatGPT);
        int diff2 = Math.abs(chatGPT-claude);
        int diff3 = Math.abs(gemini-claude);
 
        if(diff1>=10 || diff2>=10 || diff3>=10) System.out.println("check again");
        else {
            int max = Math.max(gemini,Math.max(chatGPT,claude));
            int min = Math.min(gemini,Math.min(chatGPT,claude));
            System.out.println("final "+(gemini+chatGPT+claude-min-max));
        }
    }
}