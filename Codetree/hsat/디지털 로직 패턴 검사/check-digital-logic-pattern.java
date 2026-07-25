import java.util.Scanner;
import java.util.HashMap;

public class Main {

    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);

        String S = sc.next();
        int K = sc.nextInt();
        int M = sc.nextInt();

        HashMap<Long, Integer> map = new HashMap<>();
        long mask = (1L << K) - 1L;
        int answer = 0;
        long pattern = 0;
        for (int i = 0; i < K - 1; i++) {
            pattern = (pattern << 1) | (S.charAt(i) - '0');
        }
        
        for (int i = 0; i + K <= S.length(); i++) {
            pattern = (pattern << 1) | (S.charAt(i) - '0');
            pattern &= mask;
            int cnt = map.merge(pattern, 1, (a, b) -> a + b);
            if (cnt == M) {
                answer = 1;
                break;
            }
        }

        System.out.println(answer);
    }
}