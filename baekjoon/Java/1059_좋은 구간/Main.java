import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	static StringTokenizer st;

	static int len, N;
	static int[] list; // 집합 S

	static int answer = 0;

	public static void main(String[] args) throws IOException {
		len = Integer.parseInt(br.readLine());
		st = new StringTokenizer(br.readLine());
		list = new int[len];
		for (int idx = 0; idx < len; idx++) {
			list[idx] = Integer.parseInt(st.nextToken());
		}
		N = Integer.parseInt(br.readLine());

		// 정렬
		Arrays.sort(list);

		// S1 < N < S2 범위 찾기
		int left = 0, right = 1001;
		for (int s : list) {
			if (s <= N) left = s;

			if (s >= N) {
				right = s;
				break;
			}
		}

		// 좋은 구간 구하기
		if (left != N && right != N) { // N은 집합에 포함되어 있지 않음
			for (int start = left + 1; start <= N; start++) {
				for (int end = N; end < right; end++) {
					if (start == end) continue; // start < end
					answer++;
				}
			}
		}

		bw.write(String.valueOf(answer));
		bw.flush();
		bw.close();
	}
}