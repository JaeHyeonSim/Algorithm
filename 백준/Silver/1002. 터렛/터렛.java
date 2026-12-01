import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int T = Integer.parseInt(st.nextToken());
		for (int test_case = 1; test_case <= T; test_case++) {
			st = new StringTokenizer(br.readLine());
			int x1 = Integer.parseInt(st.nextToken());
			int y1 = Integer.parseInt(st.nextToken());
			int r1 = Integer.parseInt(st.nextToken());
			int x2 = Integer.parseInt(st.nextToken());
			int y2 = Integer.parseInt(st.nextToken());
			int r2 = Integer.parseInt(st.nextToken());
			
			
			double dist = Math.sqrt(Math.pow(Math.abs(x2 - x1), 2) + Math.pow(Math.abs(y2 - y1), 2));
			int rp = r1 + r2;
			int rn = Math.abs(r1 - r2);
			
			int able = 2;
			if (x1 == x2 && y1 == y2) {
				if (r1 == r2) {
					able = -1;
				} else {
					able = 0;
				}
			} else if (dist > rp) {
				able = 0;
			} else if (dist == rp) {
				able = 1;
			} else {
				if (dist == rn) {
					able = 1;
				} else if (dist < rn) {
					able = 0;
				}
			}

			System.out.println(able);
		}
		
	}

}