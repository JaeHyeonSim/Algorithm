import java.util.Arrays;
import java.util.Scanner;

public class Main {
	
	static int[] bucket = new int[101];
	static int[] answer = new int[101];
	static int N;
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		N = sc.nextInt();
		
		// 1 + 2 + 3 + 4 -> S(n-1) + 1 부터
		// 1 + 2 + 4 + 8 -> sum(n-1) + 1 까지 가능
		// S1 = 1, S2 = 2, ..., Sn = S(n-1) + 1 ~ sum(Sn-1) + 1
		
		Arrays.fill(bucket, 0);
		Arrays.fill(answer, 0);
		bucket[1] = N;
		
		int sum = ideal(1, 0);
		if (sum != N) {
			System.out.println(-1);
		} else {
			int ch = 1;
			for (int bi = 1; bucket[bi] > 0; bi++) {
				answer[bucket[bi]] = ch++;
			}
			
			ch = 1;
			for (int bi = 1; bucket[bi] > 0; bi++) {
				int cnt = 1;
				for (int ai = bucket[bi]; (ai <= N) && (cnt < bucket[bi]); ai++) {
					if (answer[ai] != 0) { continue; }
					answer[ai] = ch;
					cnt++;
				}
				ch++;
			}
			for (int ai = 1; ai <= N; ai++) {
				System.out.print((char)(answer[ai] + 'A' - 1));
			}
			System.out.println();
		}
	}
	
	static int ideal(int idx, int sum) {
		if (sum >= N) {
			return sum;
		}
		
		for (int i = sum + 1; i >= bucket[idx - 1] + 1; i--) {
			if (sum + i > N) { continue; }
			bucket[idx] = i;
			int s = ideal(idx + 1, sum + i);
			if (s == N) {
				sum = s;
				break;
			}
		}
		
		return sum;
	}
	
}
