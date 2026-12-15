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

	static int nodeCnt, queryCnt;
	static int[] parent;

	static int answer = 0;

	static int find(int x) {
		if (parent[x] == x) return x;
		return parent[x] = find(parent[x]);
	}

	static void union(int a, int b) { // a < b
		int rootA = find(a);
		int rootB = find(b);

		if (rootA != rootB) parent[rootA] = rootB;
	}

	public static void main(String[] args) throws IOException {
		// 입력
		nodeCnt = Integer.parseInt(br.readLine());
		queryCnt = Integer.parseInt(br.readLine());

		parent = new int[nodeCnt + 1];
		for (int idx = 1; idx <= nodeCnt; idx++) {
			parent[idx] = idx;
		}

		for (int idx = 0; idx < queryCnt; idx++) {
			st = new StringTokenizer(br.readLine());
			int u = Integer.parseInt(st.nextToken());
			int v = Integer.parseInt(st.nextToken());

			int left = find(u);
			while (left < v) {
				union(left, left + 1);
				left = find(left);
			}
		}

		// 남은 방 세기
		int roomIdx = 1;
		while (roomIdx <= nodeCnt) {
			answer++;
			roomIdx = find(roomIdx) + 1;
		}

		bw.write(String.valueOf(answer));
		bw.flush();
		bw.close();
	}
}