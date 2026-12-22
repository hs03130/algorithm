import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	static StringTokenizer st;

	static int[] A, B, C;
	static double min = Double.MAX_VALUE, max = 0;
	static double answer = -1;

	static final int X = 0, Y = 1;

	static double distance(int[] a, int[] b) {
		int dx = a[X] - b[X];
		int dy = a[Y] - b[Y];
		return Math.sqrt(dx * dx + dy * dy);
	}

	static void calc(int[] a, int[] b, int[] c) {
		double result = 2 * (distance(a, b) + distance(a, c));

		min = Math.min(min, result);
		max = Math.max(max, result);
	}

	static boolean check() {
		// 세 점이 같은 직선 위에 있는지 확인
		return (long) (B[X] - A[X]) * (C[Y] - A[Y]) == (long) (B[Y] - A[Y]) * (C[X] - A[X]);
	}

	public static void main(String[] args) throws IOException {
		st = new StringTokenizer(br.readLine());
		A = new int[] { Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()) };
		B = new int[] { Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()) };
		C = new int[] { Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()) };

		// 평행사변형을 만들 수 없는 경우는 계산하지 않음
		if (!check()) {
			calc(A, B, C);
			calc(B, A, C);
			calc(C, A, B);

			answer = max - min;
		}

		bw.write(String.valueOf(answer));
		bw.flush();
		bw.close();
	}
}