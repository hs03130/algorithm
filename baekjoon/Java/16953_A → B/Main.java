import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	static StringTokenizer st;

	static int start, target;
	static ArrayDeque<int[]> Q;
	static int answer = -1;

	static final int NUM = 0, CNT = 1;

	public static void main(String[] args) throws IOException {
		st = new StringTokenizer(br.readLine());
		start = Integer.parseInt(st.nextToken());
		target = Integer.parseInt(st.nextToken());

		Q = new ArrayDeque<>();
		Q.offer(new int[] { target, 0 });

		while (!Q.isEmpty()) {
			int[] cur = Q.poll();

			if (cur[NUM] == start) {
				if (answer == -1 || answer > cur[CNT]) answer = cur[CNT] + 1;
				continue;
			}

			// 끝이 1인 경우 지우고 이어서
			if (cur[NUM] > 9 && cur[NUM] % 10 == 1) {
				Q.offer(new int[] { cur[NUM] / 10, cur[CNT] + 1 });
			}

			// 짝수인 경우 2로 나눠서 이어서
			if (cur[NUM] % 2 == 0) {
				Q.offer(new int[] { cur[NUM] / 2, cur[CNT] + 1 });
			}
		}

		bw.write(String.valueOf(answer));
		bw.flush();
		bw.close();
	}
}